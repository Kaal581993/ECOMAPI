-- Purpose: Specification header table (e.g., "Display", "Fabric")

CREATE SEQUENCE spec_header_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE spec_headers (
    id NUMBER DEFAULT spec_header_seq.NEXTVAL PRIMARY KEY,
    product_id NUMBER NOT NULL,
    name VARCHAR2(120) NOT NULL,
    sort_order NUMBER DEFAULT 0 NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_spec_header_product
        FOREIGN KEY (product_id)
        REFERENCES products (id)
        ON DELETE CASCADE,
    CONSTRAINT uq_spec_headers_name_per_product UNIQUE (product_id, name)
);

-- Indexes
CREATE INDEX ix_spec_headers_product ON spec_headers(product_id);
