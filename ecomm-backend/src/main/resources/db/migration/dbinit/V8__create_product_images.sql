-- Purpose: Product images linked to products

CREATE SEQUENCE product_image_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE product_images (
    id BIGINT NOT NULL PRIMARY KEY DEFAULT nextval('product_image_seq'),
    product_id BIGINT NOT NULL,
    url VARCHAR(1024) NOT NULL,
    alt_text VARCHAR(255),
    sort_order INT DEFAULT 0 NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_product_images_product
        FOREIGN KEY (product_id)
        REFERENCES products (id)
        ON DELETE CASCADE
);

-- Index
CREATE INDEX ix_product_images_product ON product_images(product_id);
