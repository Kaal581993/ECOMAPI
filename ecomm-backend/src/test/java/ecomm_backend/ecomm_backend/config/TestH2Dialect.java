package ecomm_backend.ecomm_backend.config;

import org.hibernate.dialect.H2Dialect;

/**
 * Custom H2 dialect for tests that ensures unquoted table names
 */
public class TestH2Dialect extends H2Dialect {

    public TestH2Dialect() {
        super();
    }

    @Override
    public String getTableTypeString() {
        return " table";
    }

    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }

    @Override
    public boolean supportsIfExistsAfterTableName() {
        return false;
    }

    @Override
    public String getDropTableString(String tableName) {
        return "drop table if exists " + tableName;
    }

    @Override
    public String getCreateTableString() {
        return "create table";
    }

    @Override
    public boolean hasAlterTable() {
        return true;
    }

    @Override
    public String getForUpdateString() {
        return "";
    }

    @Override
    public boolean dropConstraints() {
        return false;
    }

    @Override
    public boolean supportsColumnCheck() {
        return true;
    }

    @Override
    public boolean supportsTableCheck() {
        return true;
    }

    @Override
    public String getQuerySequencesString() {
        return "select sequence_name from information_schema.sequences";
    }
}