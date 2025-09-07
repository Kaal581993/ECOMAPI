#!/usr/bin/env python3
"""
check_migrations_vs_entities.py
--------------------------------
Validates consistency between Java JPA entities and SQL migration scripts.

Outputs:
  - migration_entity_report_v2.json  (structured comparison report)
  - migration_fixes_v2.sql           (auto-generated SQL suggestions)

Author: Viral Prajapati (refactored by ChatGPT)
Date: 06-Sep-2025
"""

import os
import re
import json
import argparse
from collections import defaultdict


# -------------------------------
# Helpers: Parse Java Entities
# -------------------------------
def parse_java_entities(java_root):
    entities = {}
    for root, _, files in os.walk(java_root):
        for f in files:
            if f.endswith(".java"):
                path = os.path.join(root, f)
                with open(path, "r", encoding="utf-8") as fh:
                    content = fh.read()

                # Only parse annotated @Entity classes
                if "@Entity" not in content:
                    continue

                # Find class name
                class_match = re.search(r"class\s+(\w+)", content)
                if not class_match:
                    continue
                class_name = class_match.group(1)

                # Table name if @Table(name="...")
                table_match = re.search(r'@Table\s*\(\s*name\s*=\s*"([^"]+)"', content)
                table_name = table_match.group(1) if table_match else class_name.lower()

                # Find fields
                fields = {}
                for field_match in re.finditer(r"(private|protected|public)\s+([\w<>]+)\s+(\w+);", content):
                    f_type = field_match.group(2)
                    f_name = field_match.group(3)
                    fields[f_name] = f_type

                entities[table_name] = {
                    "class": class_name,
                    "fields": fields
                }

    return entities


# -------------------------------
# Helpers: Parse SQL Migrations
# -------------------------------
def parse_sql_migrations(sql_root):
    tables = {}
    for root, _, files in os.walk(sql_root):
        for f in files:
            if not f.endswith(".sql"):
                continue
            path = os.path.join(root, f)
            with open(path, "r", encoding="utf-8") as fh:
                content = fh.read()

            for create in re.finditer(r"CREATE\s+TABLE\s+(\w+)\s*\((.*?)\);", content, re.S | re.I):
                table_name = create.group(1).lower()
                body = create.group(2)

                cols = {}
                for col_def in body.split(","):
                    col_match = re.match(r"\s*(\w+)\s+([\w()]+)", col_def.strip())
                    if col_match:
                        col_name = col_match.group(1).lower()
                        col_type = col_match.group(2).upper()
                        cols[col_name] = col_type

                tables[table_name] = cols

    return tables


# -------------------------------
# Compare Entities vs SQL Tables
# -------------------------------
def compare(entities, tables):
    report = {
        "missing_in_sql": defaultdict(list),
        "missing_in_entity": defaultdict(list),
        "type_mismatches": defaultdict(list),
    }

    # Check for missing tables/fields
    for table, entity in entities.items():
        if table not in tables:
            report["missing_in_sql"][table].append("Entire table missing in SQL")
            continue

        sql_cols = tables[table]
        for field, f_type in entity["fields"].items():
            if field.lower() not in sql_cols:
                report["missing_in_sql"][table].append(field)
            else:
                sql_type = sql_cols[field.lower()]
                # Simplistic type mapping check
                if "string" in f_type.lower() and "CHAR" not in sql_type:
                    report["type_mismatches"][table].append((field, f_type, sql_type))
                elif "long" in f_type.lower() and "NUMBER" not in sql_type:
                    report["type_mismatches"][table].append((field, f_type, sql_type))

    # Check for extra SQL cols missing in entity
    for table, cols in tables.items():
        if table not in entities:
            report["missing_in_entity"][table].extend(list(cols.keys()))
        else:
            for col in cols.keys():
                if col not in [f.lower() for f in entities[table]["fields"].keys()]:
                    report["missing_in_entity"][table].append(col)

    return report


# -------------------------------
# Suggestions (Auto SQL Fixes)
# -------------------------------
def generate_sql_suggestions(report):
    suggestions = []

    for table, cols in report["missing_in_sql"].items():
        if "Entire table missing in SQL" in cols:
            suggestions.append(f"-- Suggestion: CREATE TABLE {table} (...)")
        else:
            for col in cols:
                suggestions.append(f"-- Suggestion: ALTER TABLE {table} ADD {col} <TYPE>;")

    for table, cols in report["missing_in_entity"].items():
        for col in cols:
            suggestions.append(f"-- Suggestion: Consider dropping {col} from {table} if not needed in entity")

    for table, mismatches in report["type_mismatches"].items():
        for (field, f_type, sql_type) in mismatches:
            suggestions.append(
                f"-- Suggestion: ALTER TABLE {table} MODIFY {field} /* Entity={f_type}, SQL={sql_type} */"
            )

    return suggestions


# -------------------------------
# Main
# -------------------------------
if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("--java", required=True, help="Path to Java entity root (src/main/java)")
    parser.add_argument("--sql", required=True, help="Path to SQL migration root (src/main/resources/db/migration/dbinit)")
    parser.add_argument("--output", required=True, help="Path to JSON output report")
    parser.add_argument("--suggestions", required=True, help="Path to SQL suggestions output")
    args = parser.parse_args()

    entities = parse_java_entities(args.java)
    tables = parse_sql_migrations(args.sql)

    report = compare(entities, tables)
    suggestions = generate_sql_suggestions(report)

    # Write JSON report
    with open(args.output, "w", encoding="utf-8") as fh:
        json.dump(report, fh, indent=2)

    # Write SQL suggestions
    with open(args.suggestions, "w", encoding="utf-8") as fh:
        fh.write("\n".join(suggestions))

    print(f"✅ Report written to {args.output}")
    print(f"✅ Suggestions written to {args.suggestions}")
