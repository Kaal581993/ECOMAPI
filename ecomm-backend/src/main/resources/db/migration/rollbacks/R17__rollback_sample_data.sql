-- =====================================================================
-- R17__rollback_sample_data.sql
-- Purpose: Rollback for V17__sample_data.sql
-- =====================================================================
DELETE FROM payments;
DELETE FROM invoices;
DELETE FROM carts;
DELETE FROM orders;
DELETE FROM order_items;
DELETE FROM products;
DELETE FROM customers;
-- Add additional DELETEs if V17 inserted into other tables
-- =====================================================================