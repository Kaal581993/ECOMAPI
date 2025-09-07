-- =====================================================================
-- R11__drop_spec_items.sql
-- Purpose: Rollback for V10__create_spec_items.sql
-- =====================================================================
DROP TABLE spec_items CASCADE CONSTRAINTS;
-- DROP SEQUENCE spec_items_seq;
-- =====================================================================

