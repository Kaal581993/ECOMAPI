-- =====================================================================
-- R14__drop_carts.sql
-- Purpose: Rollback for V10__create_carts.sql
-- =====================================================================

DROP TABLE carts CASCADE CONSTRAINTS;
DROP SEQUENCE cart_seq;
