-- V6__drop_payments.sql
-- Rollback: Drops payments table and related indexes/constraints

BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE payments CASCADE CONSTRAINTS';
EXCEPTION
    WHEN OTHERS THEN
        IF SQLCODE != -942 THEN -- ignore "table does not exist" error
            RAISE;
        END IF;
END;


-- Optional: Drop indexes individually if needed (usually CASCADE removes them)
DROP INDEX idx_payment_invoice;
DROP INDEX idx_payment_date;
DROP INDEX idx_payment_method;
DROP INDEX idx_payment_amount;
DROP INDEX idx_payment_status;
DROP INDEX idx_payment_created_by;
DROP INDEX idx_payment_updated_by;
DROP INDEX idx_payment_created_at;
DROP INDEX idx_payment_updated_at;
