-- =====================================================================
-- V13__create_order_items.sql
-- Purpose: Create table for order line items linked to orders and products
-- =====================================================================

-- Sequence
CREATE SEQUENCE order_items_seq START WITH 1 INCREMENT BY 1;

-- Table
CREATE TABLE order_items (
    id BIGINT PRIMARY KEY DEFAULT NEXTVAL('order_items_seq'),
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(19,2) NOT NULL CHECK (unit_price >= 0),
    total_price NUMERIC(19,2) NOT NULL CHECK (total_price >= 0),

    -- Audit fields
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),

    CONSTRAINT fk_order_item_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_item_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    CONSTRAINT uq_order_item UNIQUE (order_id, product_id)
);

-- Indexes
CREATE INDEX idx_order_item_order ON order_items(order_id);
CREATE INDEX idx_order_item_product ON order_items(product_id);
CREATE INDEX idx_order_item_total_price ON order_items(total_price);
CREATE INDEX idx_order_item_created_at ON order_items(created_at);
