-- =========================================================
-- CodeNest V2 Migration: Support Firebase Google Sign-In
-- Links each Firebase Google account (uid) to one user row
-- =========================================================

-- 1. Add Firebase UID and optional Google profile photo to users
ALTER TABLE users
    ADD COLUMN IF NOT EXISTS firebase_uid VARCHAR(128) UNIQUE,
    ADD COLUMN IF NOT EXISTS photo_url    TEXT;

-- 2. Allow Google-authenticated users without a local password
ALTER TABLE users
    ALTER COLUMN password_hash DROP NOT NULL;

-- 3. Speed up lookups by Firebase UID and per-user progress queries
CREATE INDEX IF NOT EXISTS idx_users_firebase_uid
    ON users(firebase_uid);

CREATE INDEX IF NOT EXISTS idx_user_learning_progress_user_id
    ON user_learning_progress(user_id);