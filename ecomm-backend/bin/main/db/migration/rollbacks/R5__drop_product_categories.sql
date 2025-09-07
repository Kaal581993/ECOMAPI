


                                                                                
-- Rollback for V5__add_product_categories.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-10  
-- Purpose: Drop product_categories table and related indexes
-- =====================================================================
-- Drop product_categories table
DROP TABLE product_categories CASCADE CONSTRAINTS;
-- Optionally drop indexes (if not auto-dropped by CASCADE) 
DROP INDEX idx_product_category_name;
DROP INDEX idx_product_category_active; 
DROP INDEX idx_product_category_parent_id;
DROP INDEX idx_product_category_created_at;
DROP INDEX idx_product_category_updated_at;
-- Drop all remaining indexes in the current schema
BEGIN
    FOR idx IN (SELECT index_name FROM user_indexes) LOOP   
        EXECUTE IMMEDIATE 'DROP INDEX "' || idx.index_name || '"';
    END LOOP;
END;            
-- =====================================================================    
-- End of R5__drop_product_categories.sql

-- --- IGNORE ---               
-- =====================================================================
                