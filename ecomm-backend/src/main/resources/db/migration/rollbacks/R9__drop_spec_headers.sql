-- Rollback for V7__create_spec_headers.sql
-- Author : Viral Prajapati
-- Date   : 2025-09-10
-- =====================================================================

DROP TABLE spec_headers CASCADE CONSTRAINTS;
DROP SEQUENCE spec_header_seq;

-- =====================================================================
-- End of R7__drop_spec_headers.sql
