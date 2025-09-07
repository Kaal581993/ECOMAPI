-- =====================================================================
-- R12__drop_orders.sql
-- Purpose: Rollback for V12__create_orders.sql
-- =====================================================================

-- Drop table
DROP TABLE orders CASCADE CONSTRAINTS;

-- Drop sequence
DROP SEQUENCE orders_seq;

-- Drop indexes explicitly (optional safety, avoids orphaned indexes in Oracle)
DECLARE
    CURSOR idx_cur IS
        SELECT index_name
        FROM user_indexes
        WHERE table_name = 'ORDERS';
BEGIN
    FOR idx IN idx_cur LOOP
        EXECUTE IMMEDIATE 'DROP INDEX ' || idx.index_name;
    END LOOP;
END;

-- =====================================================================
-- End of R12__drop_orders.sql