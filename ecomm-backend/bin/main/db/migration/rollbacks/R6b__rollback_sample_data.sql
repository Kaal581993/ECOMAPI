-- =====================================================================
-- R6b__rollback_sample_data.sql
-- Purpose: Rollback for V6__sample_data.sql
-- =====================================================================
DELETE FROM roles;
DELETE FROM permissions;
DELETE FROM users;
-- (Extend with other sample tables if data inserted there)
-- =====================================================================