-- AYM data minimisation and retention
-- 1) last activity per profile, used for deletion after inactivity (default 24 months)
ALTER TABLE aym_user_profile ADD COLUMN last_seen_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL;

-- 2) the public lookup by profile hash was removed → the hash is no longer needed
DROP INDEX IF EXISTS idx_aym_profile_hash;
UPDATE aym_user_profile SET profile_hash = NULL;

-- 3) certificate verify URLs contain only the hash (no public key / profile id)
UPDATE aym_completion_certificate SET verify_url = LEFT(verify_url, POSITION('?' IN verify_url) - 1)
 WHERE POSITION('?' IN verify_url) > 0;
