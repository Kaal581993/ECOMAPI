-- Purpose: Create product categories table

CREATE SEQUENCE product_category_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE product_categories (
    id BIGINT NOT NULL PRIMARY KEY DEFAULT nextval('product_category_seq'),
    name VARCHAR(120) NOT NULL,
    description VARCHAR(500),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT uq_product_categories_name UNIQUE (name)
);

-- Index for active flag
CREATE INDEX ix_product_categories_active ON product_categories(active);
-- Index for name
CREATE INDEX ix_product_categories_name ON product_categories(name);
-- Index for created_at
CREATE INDEX ix_product_categories_created_at ON product_categories(created_at);
-- Index for updated_at                 
CREATE INDEX ix_product_categories_updated_at ON product_categories(updated_at);
-- Composite index for name and active
CREATE INDEX ix_product_categories_name_active ON product_categories(name, active);
-- Composite index for name and created_at
CREATE INDEX ix_product_categories_name_created_at ON product_categories(name, created_at);
-- Composite index for name and updated_at
CREATE INDEX ix_product_categories_name_updated_at ON product_categories(name, updated_at);
-- Composite index for active and created_at        


                        