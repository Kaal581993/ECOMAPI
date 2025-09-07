-- -- -- =====================================================================
-- -- -- R2__drop_roles_permissions.sql
-- -- -- Author : Viral Prajapati
-- -- -- Date   : 2025-09-04
-- -- -- Purpose: Rollback for V2__create_roles_permissions.sql
-- -- -- =====================================================================

-- -- -- Drop ROLE_PERMISSIONS first (FK dependencies)
-- -- DROP TABLE role_permissions CASCADE CONSTRAINTS;

-- -- -- Drop PERMISSIONS
-- -- DROP TABLE permissions CASCADE CONSTRAINTS;

-- -- -- Drop ROLES
-- -- DROP TABLE roles CASCADE CONSTRAINTS;

-- -- -- Optionally drop indexes (if not auto-dropped by CASCADE)
-- -- DROP INDEX idx_role_name;
-- -- DROP INDEX idx_permission_name;
-- -- DROP INDEX idx_role_permission_role;
-- -- DROP INDEX idx_role_permission_perm;

-- -- -- Optional sequences cleanup (if created earlier)
-- -- -- DROP SEQUENCE roles_seq;
-- -- -- DROP SEQUENCE permissions_seq;
-- -- -- DROP SEQUENCE role_permissions_seq;

-- -- -- =====================================================================
-- -- -- End of R2__drop_roles_permissions.sql
-- -- ========================================================================

-- -- =====================================================================
-- -- R2__drop_roles_permissions.sql
-- -- Author : Viral Prajapati
-- -- Date   : 2025-09-04
-- -- Purpose: Rollback for V2__create_roles_permissions.sql
-- -- =====================================================================

-- -- Drop ROLE_PERMISSIONS first (FK dependencies)
-- DROP TABLE role_permissions CASCADE CONSTRAINTS;

-- -- Drop PERMISSIONS
-- DROP TABLE permissions CASCADE CONSTRAINTS;

-- -- Drop ROLES
-- DROP TABLE roles CASCADE CONSTRAINTS;

-- -- =====================================================================
-- -- End of R2__drop_roles_permissions.sql


-- =====================================================================
-- R3__remove_roles_permissions.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-03
-- Purpose: Rollback for V2__insert_roles_permissions.sql
-- =====================================================================

-- Remove mappings
DELETE FROM role_permissions;

-- Remove permissions
DELETE FROM permissions;

-- Remove roles
DELETE FROM roles;

-- =====================================================================
-- End of R3__remove_roles_permissions.sql
