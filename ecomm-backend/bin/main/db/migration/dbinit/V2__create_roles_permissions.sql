-- =====================================================================
-- V2__create_roles_permissions.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-04
-- Purpose: Create Roles, Permissions, and RolePermissions tables
--          with auditing support, aligned to entity definitions.
-- =====================================================================

-- =========================
-- ROLES TABLE
-- =========================
CREATE TABLE roles (
    role_id       NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name          VARCHAR2(50) NOT NULL UNIQUE,
    description   VARCHAR2(255) NOT NULL,

    -- Auditing fields (from AuditableEntity)
    created_by    VARCHAR2(100) NOT NULL,
    created_at    TIMESTAMP     DEFAULT CURRENT_TIMESTAMP NOT NULL,
    modified_by   VARCHAR2(100),
    modified_at   TIMESTAMP
);

CREATE INDEX idx_role_name ON roles(name);

-- =========================
-- PERMISSIONS TABLE
-- =========================
CREATE TABLE permissions (
    id            NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name          VARCHAR2(100) NOT NULL UNIQUE,
    description   VARCHAR2(255),

    -- Auditing fields
    created_by    VARCHAR2(100) NOT NULL,
    created_at    TIMESTAMP     DEFAULT CURRENT_TIMESTAMP NOT NULL,
    modified_by   VARCHAR2(100),
    modified_at   TIMESTAMP
);

CREATE INDEX idx_permission_name ON permissions(name);

-- =========================
-- ROLE_PERMISSIONS TABLE
-- =========================
CREATE TABLE role_permissions (
    id             NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    role_id        NUMBER NOT NULL,
    permission_id  NUMBER NOT NULL,

    -- Auditing fields
    created_by     VARCHAR2(100) NOT NULL,
    created_at     TIMESTAMP     DEFAULT CURRENT_TIMESTAMP NOT NULL,
    modified_by    VARCHAR2(100),
    modified_at    TIMESTAMP,

    CONSTRAINT fk_rp_role FOREIGN KEY (role_id) REFERENCES roles(role_id),
    CONSTRAINT fk_rp_permission FOREIGN KEY (permission_id) REFERENCES permissions(id),
    CONSTRAINT uq_role_permission UNIQUE (role_id, permission_id)
);

CREATE INDEX idx_rp_role ON role_permissions(role_id);
CREATE INDEX idx_rp_perm ON role_permissions(permission_id);

-- =====================================================================                    
-- End of V2__create_roles_permissions.sql              
