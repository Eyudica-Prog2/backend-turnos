-- Developer-only authority for protected catalog synchronization operations.
INSERT INTO jhi_authority (name) VALUES ('ROLE_DEV')
ON CONFLICT (name) DO NOTHING;
