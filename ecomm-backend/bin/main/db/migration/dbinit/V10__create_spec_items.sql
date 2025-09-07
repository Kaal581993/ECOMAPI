-- V8__create_spec_items.sql
-- Purpose: Product specification items (key/value pairs under headers)



CREATE TABLE spec_items (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id NUMBER NOT NULL,
    header_id NUMBER NOT NULL,
    spec_key VARCHAR2(120) NOT NULL,
    spec_value VARCHAR2(1000) NOT NULL,
    sort_order NUMBER DEFAULT 0 NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_spec_item_product
        FOREIGN KEY (product_id)
        REFERENCES products (id)
        ON DELETE CASCADE,
    CONSTRAINT fk_spec_item_header
        FOREIGN KEY (header_id)
        REFERENCES spec_headers (id)
        ON DELETE CASCADE,
    CONSTRAINT uq_spec_items_key_per_header_product UNIQUE (product_id, header_id, spec_key)
);

-- Indexes
CREATE INDEX ix_spec_items_product ON spec_items(product_id);
CREATE INDEX ix_spec_items_header ON spec_items(header_id);

-- Optional sequence if Oracle requires it:
-- CREATE SEQUENCE spec_item_seq START WITH 1 INCREMENT BY 1;
