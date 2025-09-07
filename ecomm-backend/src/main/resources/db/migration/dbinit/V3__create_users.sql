-- ======================================================
-- Filename : V2__create_users.sql
-- Purpose  : Create users and user_roles tables
-- Author   : Viral Prajapati
-- Date     : 2025-09-06
-- ======================================================

-- =========================
-- Create Users Table
-- =========================
CREATE TABLE users (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR2(50) NOT NULL UNIQUE,
    email VARCHAR2(100) NOT NULL UNIQUE,
    name VARCHAR2(100) NOT NULL,
    password VARCHAR2(255) NOT NULL,
    enabled NUMBER(1) DEFAULT 1 NOT NULL,
    last_login_at TIMESTAMP,

    -- Auditing
    created_by VARCHAR2(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_by VARCHAR2(50),
    modified_at TIMESTAMP
);

-- =========================
-- Create UserRoles Table
-- =========================
CREATE TABLE user_roles (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id NUMBER NOT NULL,
    role_id NUMBER NOT NULL,
    created_by VARCHAR2(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_by VARCHAR2(50),
    modified_at TIMESTAMP,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES roles(role_id)
);
CREATE UNIQUE INDEX idx_user_role ON user_roles(user_id, role_id);
-- ======================================================
-- End of V2__create_users.sql
-- ======================================================