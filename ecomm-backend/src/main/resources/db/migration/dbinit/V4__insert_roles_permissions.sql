-- ===================================================
-- Filename: V2__insert_roles_permissions.sql
-- Location: src/main/resources/db/migration/
-- Author: Viral Prajapati
-- Date: 2025-09-03
-- Description:
--   Inserts default roles and permissions for the eCommDB.
-- ===================================================

-- =========================
-- Insert default roles
-- =========================
INSERT INTO roles (name, description, created_by)
VALUES ('ROLE_ADMIN', 'Administrator with full access', 'system');

INSERT INTO roles (name, description, created_by)
VALUES ('ROLE_ACCOUNTANT', 'Handles payments and orders', 'system');

INSERT INTO roles (name, description, created_by)
VALUES ('ROLE_CUSTOMER', 'Customer with basic privileges', 'system');

INSERT INTO roles (name, description, created_by)
VALUES ('ROLE_PRODUCT_MANAGER', 'Manages products and categories', 'system');

INSERT INTO roles (name, description, created_by)
VALUES ('ROLE_PRODUCT_UPDATER', 'Updates existing product details', 'system');

-- =========================
-- Insert default permissions
-- =========================
INSERT INTO permissions (name, description, created_by)
VALUES ('USER_CREATE', 'Ability to create users', 'system');

INSERT INTO permissions (name, description, created_by)
VALUES ('USER_DELETE', 'Ability to delete users', 'system');

INSERT INTO permissions (name, description, created_by)
VALUES ('PRODUCT_CREATE', 'Ability to create products', 'system');

INSERT INTO permissions (name, description, created_by)
VALUES ('PRODUCT_UPDATE', 'Ability to update products', 'system');

INSERT INTO permissions (name, description, created_by)
VALUES ('ORDER_PROCESS', 'Ability to process orders', 'system');

INSERT INTO permissions (name, description, created_by)
VALUES ('PAYMENT_APPROVE', 'Ability to approve payments', 'system');

-- =========================
-- Role-Permission Mappings
-- =========================

-- Map ROLE_ADMIN to all permissions
INSERT INTO role_permissions (role_id, permission_id, created_by)
SELECT r.role_id, p.id, 'system'
FROM roles r
CROSS JOIN permissions p
WHERE r.name = 'ROLE_ADMIN';

-- Map ROLE_ACCOUNTANT to payment and order permissions
INSERT INTO role_permissions (role_id, permission_id, created_by)
SELECT r.role_id, p.id, 'system'
FROM roles r
JOIN permissions p ON p.name IN ('PAYMENT_APPROVE', 'ORDER_PROCESS')
WHERE r.name = 'ROLE_ACCOUNTANT';
