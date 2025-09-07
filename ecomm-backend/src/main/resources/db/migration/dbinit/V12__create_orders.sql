-- =====================================================================
-- V12__create_orders.sql
-- Purpose: Create table for customer orders (sequence-based IDs)
-- =====================================================================

-- Sequence
CREATE SEQUENCE orders_seq START WITH 1 INCREMENT BY 1;

-- Table
CREATE TABLE orders (
    id BIGINT PRIMARY KEY DEFAULT NEXTVAL('orders_seq'),
    customer_id BIGINT NOT NULL,
    status VARCHAR(50) NOT NULL,

    -- AuditableEntity fields
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_by VARCHAR(255)
);

-- Indexes
CREATE INDEX idx_orders_customer_id ON orders(customer_id);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_orders_created_at ON orders(created_at);
