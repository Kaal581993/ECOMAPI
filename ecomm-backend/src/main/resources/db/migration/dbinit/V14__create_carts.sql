-- -- V10__create_carts.sql
-- -- Purpose: Create table for shopping carts (stub version, will expand later)

-- -- Drop table if it already exists (safe for re-runs in non-prod)
-- -- Note: Optional. Remove in production migrations if you want strict history.
-- -- DROP TABLE IF EXISTS carts CASCADE;

-- -- Create sequence for ID generation
-- CREATE SEQUENCE cart_seq START WITH 1 INCREMENT BY 1;

-- -- Create table
-- CREATE TABLE carts (
--     id BIGINT PRIMARY KEY DEFAULT NEXTVAL('cart_seq'),

--     -- Audit columns (from AuditableEntity convention)
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
--     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
--     created_by VARCHAR(100),
--     updated_by VARCHAR(100)
-- );

-- -- Indexes (none yet, since Cart is stub — user_id, etc. will be added later)


-- =====================================================================
-- V10__create_carts.sql
-- Purpose: Create table for shopping carts (sequence-based ID)
-- =====================================================================

-- Create sequence for ID generation
CREATE SEQUENCE cart_seq START WITH 1 INCREMENT BY 1;

-- Create table
CREATE TABLE carts (
    id BIGINT PRIMARY KEY DEFAULT NEXTVAL('cart_seq'),

    -- Audit columns (from AuditableEntity convention)
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    created_by VARCHAR(100),
    updated_by VARCHAR(100)
);

-- Indexes (to be added later when user_id or items relation is introduced)
