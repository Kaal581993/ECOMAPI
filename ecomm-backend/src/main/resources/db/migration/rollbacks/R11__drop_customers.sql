-- =====================================================================
-- R14__drop_customers.sql
-- Purpose: Rollback for V14__create_customers.sql
-- =====================================================================

DROP TABLE customers CASCADE CONSTRAINTS;
DROP SEQUENCE customers_seq;

-- Optional: Drop indexes explicitly (for Oracle/Postgres safety)
DECLARE
    CURSOR idx_cur IS
        SELECT index_name
        FROM user_indexes
        WHERE table_name = 'CUSTOMERS';
BEGIN
    FOR idx IN idx_cur LOOP
        EXECUTE IMMEDIATE 'DROP INDEX ' || idx.index_name;
    END LOOP;
END;

