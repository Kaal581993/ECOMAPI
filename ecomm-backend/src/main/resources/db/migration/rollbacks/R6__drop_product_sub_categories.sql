-- Rollback for V6__create_product_sub_categories.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-10  
-- =====================================================================

-- Drop table
DROP TABLE product_sub_categories CASCADE CONSTRAINTS;

-- Drop sequence
DROP SEQUENCE product_sub_category_seq;

-- Drop indexes explicitly if not auto-dropped
DROP INDEX ix_subcat_category;
DROP INDEX ix_subcat_active;

-- =====================================================================
-- End of R6__drop_product_sub_categories.sql
