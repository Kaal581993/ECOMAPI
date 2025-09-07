-- -- V3__rollback.sql
-- DROP TABLE products CASCADE CONSTRAINTS;


-- DROP SEQUENCE products_seq;          
-- -- Optional: Drop indexes if they were created separately       
-- DROP INDEX idx_product_name;
-- DROP INDEX idx_product_price;
-- DROP INDEX idx_product_stock;
-- DROP INDEX idx_product_category;
-- DROP INDEX idx_product_created_at;
-- DROP INDEX idx_product_updated_at;
-- DROP INDEX idx_product_sku;
-- DROP INDEX idx_product_unique_sku;
-- DROP INDEX idx_product_category_name;
-- DROP INDEX idx_product_price_range;
-- DROP INDEX idx_product_stock_status;
-- DROP INDEX idx_product_created_at_range;
-- DROP INDEX idx_product_updated_at_range;
-- DROP INDEX idx_product_name_price;
-- DROP INDEX idx_product_name_category;        
-- DROP INDEX idx_product_name_stock;
-- DROP INDEX idx_product_name_created_at;
-- DROP INDEX idx_product_name_updated_at;
-- DROP INDEX idx_product_price_category;
-- DROP INDEX idx_product_price_stock;
-- DROP INDEX idx_product_price_created_at;
-- DROP INDEX idx_product_price_updated_at;
-- DROP INDEX idx_product_category_stock;
-- DROP INDEX idx_product_category_created_at;  
-- DROP INDEX idx_product_category_updated_at;  
-- DROP INDEX idx_product_stock_created_at; 
-- DROP INDEX idx_product_stock_updated_at; 
-- DROP INDEX idx_product_created_at_updated_at;    
-- DROP INDEX idx_product_name_price_category;  
-- DROP INDEX idx_product_name_price_stock; 
-- DROP INDEX idx_product_name_price_created_at;
-- DROP INDEX idx_product_name_price_updated_at;
-- DROP INDEX idx_product_name_category_stock;
-- DROP INDEX idx_product_name_category_created_at;
-- DROP INDEX idx_product_name_category_updated_at;
-- DROP INDEX idx_product_name_stock_created_at;
-- DROP INDEX idx_product_name_stock_updated_at;
-- DROP INDEX idx_product_name_created_at_updated_at;
-- DROP INDEX idx_product_price_category_stock;
-- DROP INDEX idx_product_price_category_created_at;
-- DROP INDEX idx_product_price_category_updated_at;
-- DROP INDEX idx_product_price_stock_created_at;
-- DROP INDEX idx_product_price_stock_updated_at;       
-- DROP INDEX idx_product_price_created_at_updated_at;
-- DROP INDEX idx_product_category_stock_created_at;        
-- DROP INDEX idx_product_category_stock_updated_at;    
-- DROP INDEX idx_product_category_created_at_updated_at;
-- DROP INDEX idx_product_stock_created_at_updated_at;
-- DROP INDEX idx_product_name_price_category_stock;
-- DROP INDEX idx_product_name_price_category_created_at;
-- DROP INDEX idx_product_name_price_category_updated_at;
-- DROP INDEX idx_product_name_price_stock_created_at;  
-- DROP INDEX idx_product_name_price_stock_updated_at;
-- DROP INDEX idx_product_name_price_created_at_updated_at;
-- DROP INDEX idx_product_name_category_stock_created_at;
-- DROP INDEX idx_product_name_category_stock_updated_at;
-- DROP INDEX idx_product_name_category_created_at_updated_at;
-- DROP INDEX idx_product_name_stock_created_at_updated_at;
-- DROP INDEX idx_product_price_category_stock_created_at;  


-- V5__rollback_products.sql
-- Purpose: Rollback for V5__create_products.sql

-- Drop indexes (if they exist)
DROP INDEX IF EXISTS ix_products_category;
DROP INDEX IF EXISTS ix_products_subcategory;
DROP INDEX IF EXISTS ix_products_active;

-- Drop constraints
ALTER TABLE products DROP CONSTRAINT uq_products_sku;
ALTER TABLE products DROP CONSTRAINT fk_products_category;
ALTER TABLE products DROP CONSTRAINT fk_products_subcategory;

-- Drop table
DROP TABLE IF EXISTS products CASCADE;

-- Drop sequence
DROP SEQUENCE IF EXISTS product_seq;
