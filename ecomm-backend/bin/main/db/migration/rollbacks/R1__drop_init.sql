-- ===================================================
-- Filename: R1__rollback_init.sql
-- Location: src/main/resources/db/rollback/
-- Author: Viral Prajapati
-- Date: 2025-09-06
-- Description:
--   Rollback script for V1__init_schema.sql
-- ===================================================

DROP TABLE IF EXISTS Payments CASCADE;
DROP TABLE IF EXISTS Order_Items CASCADE;
DROP TABLE IF EXISTS Orders CASCADE;
DROP TABLE IF EXISTS Products CASCADE;
DROP TABLE IF EXISTS Role_Permission CASCADE;
DROP TABLE IF EXISTS User_Role CASCADE;
DROP TABLE IF EXISTS Permissions CASCADE;
DROP TABLE IF EXISTS Roles CASCADE;
DROP TABLE IF EXISTS Users CASCADE;
-- Note: The order of drops is important due to foreign key constraints.
-- CASCADE ensures dependent objects are also removed.
-- This rollback script is intended to completely remove the schema created by V1__init_schema.sql.
-- Use with caution in production environments.
-- Always back up data before running destructive operations.
-- This script is primarily for development and testing purposes.
-- In production, use Flyway's built-in versioning and migration management.
-- Ensure no residual objects remain that could interfere with future migrations.
-- Verify the schema state after execution to confirm successful rollback.
-- Consider logging or auditing the rollback operation for traceability.            
-- Test the rollback script in a safe environment before applying it to production. 
-- Adjust the script as necessary to fit specific database configurations or requirements.  
-- Review and update the script periodically to align with evolving database schemas and practices.
-- Always follow best practices for database management and migration.
-- Consult with database administrators or team members if unsure about any operations.
-- Document any changes made to the rollback script for future reference.
-- This script is part of the overall database migration strategy for the eCommDB project.
-- Ensure consistency and integrity of the database schema throughout the migration lifecycle.
-- End of R1__rollback_init.sql