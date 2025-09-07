-- Purpose: Sub-categories grouped under categories

CREATE SEQUENCE product_sub_category_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE product_sub_categories (
    id NUMBER DEFAULT product_sub_category_seq.NEXTVAL PRIMARY KEY,
    category_id NUMBER NOT NULL,
    name VARCHAR2(120) NOT NULL,
    description VARCHAR2(500),
    active NUMBER(1) DEFAULT 1 NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_subcat_category
        FOREIGN KEY (category_id)
        REFERENCES product_categories (id)
        ON DELETE CASCADE,
    CONSTRAINT uq_subcat_name_per_category UNIQUE (category_id, name)
);

-- Indexes
CREATE INDEX ix_subcat_category ON product_sub_categories(category_id);
CREATE INDEX ix_subcat_active ON product_sub_categories(active);
