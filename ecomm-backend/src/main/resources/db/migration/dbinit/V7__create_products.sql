-- V5__create_products.sql
-- Purpose: Product catalog table

CREATE SEQUENCE product_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE products (
    id BIGINT NOT NULL PRIMARY KEY DEFAULT NEXTVAL('product_seq'),
    sku VARCHAR(64) NOT NULL,
    name VARCHAR(180) NOT NULL,
    description VARCHAR(4000),
    price NUMERIC(19,4) NOT NULL,
    tax_class VARCHAR(64),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    category_id BIGINT NOT NULL,
    sub_category_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Constraints
ALTER TABLE products ADD CONSTRAINT uq_products_sku UNIQUE (sku);

ALTER TABLE products
    ADD CONSTRAINT fk_products_category FOREIGN KEY (category_id)
    REFERENCES product_categories(id);

ALTER TABLE products
    ADD CONSTRAINT fk_products_subcategory FOREIGN KEY (sub_category_id)
    REFERENCES product_sub_categories(id);

-- Indexes
CREATE INDEX ix_products_category ON products(category_id);
CREATE INDEX ix_products_subcategory ON products(sub_category_id);
CREATE INDEX ix_products_active ON products(active);
