-- =====================================================================
-- V11__create_customers.sql
-- Purpose: Create customers table linked 1:1 with users
-- =====================================================================

-- Sequence
CREATE SEQUENCE customers_seq START WITH 1 INCREMENT BY 1;

-- Table
CREATE TABLE customers (
    id BIGINT PRIMARY KEY DEFAULT NEXTVAL('customers_seq'),
    user_id BIGINT NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,
    email      VARCHAR(150) NOT NULL,
    phone_number VARCHAR(20),
    address    VARCHAR(255),

    -- Auditing columns
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),

    CONSTRAINT fk_customer_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT uq_customer_email UNIQUE (email),
    CONSTRAINT ck_customer_phone CHECK (phone_number IS NULL OR REGEXP_LIKE(phone_number, '^[0-9+()-]*$'))
);

-- Indexes
CREATE INDEX idx_customer_user_id ON customers(user_id);
CREATE INDEX idx_customer_email ON customers(email);
CREATE INDEX idx_customer_last_name ON customers(last_name);
CREATE INDEX idx_customer_created_at ON customers(created_at);
