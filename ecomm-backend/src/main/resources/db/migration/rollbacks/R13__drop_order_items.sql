-- =====================================================================
-- R13__drop_order_items.sql
-- Purpose: Rollback for V13__create_order_items.sql
-- =====================================================================

DROP TABLE order_items CASCADE CONSTRAINTS;
DROP SEQUENCE order_items_seq;

-- Drop indexes explicitly (safety cleanup, avoids orphans in Oracle/Postgres)
DECLARE
    CURSOR idx_cur IS
        SELECT index_name
        FROM user_indexes
        WHERE table_name = 'ORDER_ITEMS';
BEGIN
    FOR idx IN idx_cur LOOP
        EXECUTE IMMEDIATE 'DROP INDEX ' || idx.index_name;
    END LOOP;
END;
/
