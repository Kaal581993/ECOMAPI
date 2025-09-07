-- Remove all rows from roles_permissions table
DELETE FROM roles_permissions;

-- Remove all rows from roles table
DELETE FROM roles;          

-- Remove all rows from permissions table
DELETE FROM permissions;            

-- Drop the roles_permissions table             
DROP TABLE roles_permissions;               
-- Drop the roles table
DROP TABLE roles;                           
-- Drop the permissions table                                           
DROP TABLE permissions;         
-- Optionally, drop indexes if they were created separately 
DROP INDEX idx_role_name;           
DROP INDEX idx_permission_name; 
DROP INDEX idx_role_permission_role;
DROP INDEX idx_role_permission_perm;

-- Drop all remaining indexes in the current schema
BEGIN
    FOR idx IN (SELECT index_name FROM user_indexes) LOOP
        EXECUTE IMMEDIATE 'DROP INDEX "' || idx.index_name || '"';
    END LOOP;
END;

    