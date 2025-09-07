-- ======================================================
-- Filename : R2__rollback_users.sql
-- Purpose  : Drop users and user_roles tables
-- Author   : Viral Prajapati
-- Date     : 2025-09-06
-- ======================================================

DROP TABLE user_roles CASCADE CONSTRAINTS;
DROP TABLE users CASCADE CONSTRAINTS;
-- Optionally drop indexes (if not auto-dropped by CASCADE)
DROP INDEX idx_user_role;
-- ======================================================       
