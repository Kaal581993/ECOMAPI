-- Rollback for V6__create_product_images.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-10  
-- =====================================================================

-- Drop table
DROP TABLE product_images CASCADE CONSTRAINTS;

-- Drop sequence
DROP SEQUENCE product_image_seq;

-- Drop index explicitly if needed
DROP INDEX ix_product_images_product;

-- =====================================================================
-- End of R6__drop_product_images.sql
