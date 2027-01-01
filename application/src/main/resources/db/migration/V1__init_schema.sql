-- =========================================================
-- CodeNest Initial Schema (PostgreSQL + Flyway V1)
-- Matches all 11 endpoints in src/config/api.ts and seed JSONs
-- =========================================================

-- 1. Showcased Languages (languages.json)
CREATE TABLE languages (
    id              VARCHAR(50)  PRIMARY KEY,
    symbol          VARCHAR(16)  NOT NULL,
    name            VARCHAR(80)  NOT NULL,
    lesson_count    INTEGER      NOT NULL DEFAULT 0,
    category        VARCHAR(50)  NOT NULL,
    search_term     VARCHAR(80)  NOT NULL,
    badge_classes   VARCHAR(180) NOT NULL,
    tutorial_id     VARCHAR(100) NOT NULL,
    sort_order      INTEGER      NOT NULL DEFAULT 0
);

-- 2. YouTube Video Courses (youtubeCourses.json)
CREATE TABLE youtube_courses (
    id              VARCHAR(80)  PRIMARY KEY,
    title           VARCHAR(120) NOT NULL,
    tag             VARCHAR(30)  NOT NULL,
    accent_class    VARCHAR(80)  NOT NULL,
    badge_classes   VARCHAR(180) NOT NULL,
    description     TEXT         NOT NULL,
    instructor      VARCHAR(120) NOT NULL,
    duration        VARCHAR(40)  NOT NULL,
    youtube_url     TEXT         NOT NULL,
    tutorial_id     VARCHAR(100),
    sort_order      INTEGER      NOT NULL DEFAULT 0
);

-- 3. Articles Catalog (articlesCatalog.json)
CREATE TABLE articles (
    id              VARCHAR(100) PRIMARY KEY,
    tag             VARCHAR(60)  NOT NULL,
    badge_classes   VARCHAR(180) NOT NULL,
    read_time       VARCHAR(40)  NOT NULL,
    title           VARCHAR(200) NOT NULL,
    summary         TEXT         NOT NULL,
    author          VARCHAR(100) NOT NULL,
    published_date  VARCHAR(40)  NOT NULL,
    banner_key      VARCHAR(60),
    sections        JSONB        NOT NULL DEFAULT '[]'::jsonb,
    sort_order      INTEGER      NOT NULL DEFAULT 0
);

-- 4. Full Multi-Chapter Article Series (articleSeries.json)
CREATE TABLE article_series (
    id              VARCHAR(100) PRIMARY KEY REFERENCES articles(id) ON DELETE CASCADE,
    title           VARCHAR(200) NOT NULL,
    subtitle        TEXT         NOT NULL,
    tag             VARCHAR(60)  NOT NULL,
    badge_classes   VARCHAR(180) NOT NULL,
    chapters        JSONB        NOT NULL DEFAULT '[]'::jsonb
);

-- 5. Learning Paths / Tracks (learningPathsSummary.json & learningTracks.json)
CREATE TABLE learning_paths (
    id                  VARCHAR(50)  PRIMARY KEY,
    slug                VARCHAR(50)  NOT NULL UNIQUE,
    title               VARCHAR(120) NOT NULL,
    short_title         VARCHAR(60)  NOT NULL,
    description         TEXT         NOT NULL,
    icon_key            VARCHAR(40)  NOT NULL,
    badge_classes       VARCHAR(180) NOT NULL,
    accent              VARCHAR(20)  NOT NULL,
    difficulty_range    VARCHAR(60)  NOT NULL,
    estimated_duration  VARCHAR(40)  NOT NULL,
    milestone_count     INTEGER      NOT NULL DEFAULT 12,
    introduction        TEXT         NOT NULL,
    objectives          JSONB        NOT NULL DEFAULT '[]'::jsonb,
    prerequisites       JSONB        NOT NULL DEFAULT '[]'::jsonb,
    final_project       JSONB        NOT NULL DEFAULT '{}'::jsonb,
    sort_order          INTEGER      NOT NULL DEFAULT 0
);

-- 6. Learning Path Phases (3 tracks x 12 phases = 36 rows)
CREATE TABLE learning_phases (
    id                  VARCHAR(100) PRIMARY KEY,
    path_id             VARCHAR(50)  NOT NULL REFERENCES learning_paths(id) ON DELETE CASCADE,
    phase_number        INTEGER      NOT NULL,
    slug                VARCHAR(60)  NOT NULL,
    title               VARCHAR(160) NOT NULL,
    description         TEXT         NOT NULL,
    difficulty          VARCHAR(30)  NOT NULL,
    estimated_duration  VARCHAR(40)  NOT NULL,
    assessment_topic    TEXT         NOT NULL,
    revision_notes      JSONB        NOT NULL DEFAULT '[]'::jsonb,
    mini_project        JSONB,
    UNIQUE (path_id, phase_number),
    UNIQUE (path_id, slug)
);

CREATE INDEX idx_learning_phases_path_id ON learning_phases(path_id);

-- 7. Phase Lesson Summaries
CREATE TABLE phase_lessons (
    id                  VARCHAR(180) PRIMARY KEY,
    phase_id            VARCHAR(100) NOT NULL REFERENCES learning_phases(id) ON DELETE CASCADE,
    path_id             VARCHAR(50)  NOT NULL REFERENCES learning_paths(id) ON DELETE CASCADE,
    phase_number        INTEGER      NOT NULL,
    lesson_number       INTEGER      NOT NULL,
    slug                VARCHAR(160) NOT NULL,
    title               VARCHAR(200) NOT NULL,
    duration            VARCHAR(30)  NOT NULL,
    difficulty          VARCHAR(30)  NOT NULL,
    has_full_content    BOOLEAN      NOT NULL DEFAULT FALSE,
    UNIQUE (phase_id, slug)
);

CREATE INDEX idx_phase_lessons_phase_id ON phase_lessons(phase_id);
CREATE INDEX idx_phase_lessons_path_id  ON phase_lessons(path_id);

-- 8. Full Interactive Rich Lessons (richLessons.json)
CREATE TABLE rich_lessons (
    lesson_key          VARCHAR(220) PRIMARY KEY,
    path_id             VARCHAR(50)  NOT NULL REFERENCES learning_paths(id) ON DELETE CASCADE,
    phase_number        INTEGER      NOT NULL,
    lesson_number       INTEGER      NOT NULL,
    slug                VARCHAR(160) NOT NULL,
    title               VARCHAR(200) NOT NULL,
    difficulty          VARCHAR(30)  NOT NULL,
    read_time           VARCHAR(30)  NOT NULL,
    content             JSONB        NOT NULL,
    updated_at          TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_rich_lessons_path_phase ON rich_lessons(path_id, phase_number);

-- 9. Legacy Interactive Tutorials (tutorials.json)
CREATE TABLE tutorials (
    id                  VARCHAR(100) PRIMARY KEY,
    slug                VARCHAR(100) NOT NULL UNIQUE,
    title               VARCHAR(160) NOT NULL,
    short_tag           VARCHAR(40)  NOT NULL,
    short_tag_color     VARCHAR(100) NOT NULL,
    difficulty          VARCHAR(30)  NOT NULL,
    category            VARCHAR(40)  NOT NULL,
    description         TEXT         NOT NULL,
    full_description    TEXT         NOT NULL,
    lesson_count        INTEGER      NOT NULL DEFAULT 0,
    duration            VARCHAR(40)  NOT NULL,
    duration_minutes    INTEGER      NOT NULL DEFAULT 0,
    popularity          INTEGER      NOT NULL DEFAULT 0,
    created_order       INTEGER      NOT NULL DEFAULT 0,
    featured            BOOLEAN      NOT NULL DEFAULT FALSE,
    artwork_key         VARCHAR(30)  NOT NULL,
    default_lesson_id   VARCHAR(100) NOT NULL,
    chapters            JSONB        NOT NULL DEFAULT '[]'::jsonb,
    lessons             JSONB        NOT NULL DEFAULT '{}'::jsonb
);

-- 10. Playground Presets (playgroundPresets.json)
CREATE TABLE playground_presets (
    id          VARCHAR(80)  PRIMARY KEY,
    label       VARCHAR(120) NOT NULL,
    filename    VARCHAR(100) NOT NULL,
    language    VARCHAR(30)  NOT NULL,
    code        TEXT         NOT NULL,
    sort_order  INTEGER      NOT NULL DEFAULT 0
);

-- 11. Practice Challenges (practiceChallenges.json)
CREATE TABLE practice_challenges (
    id                        VARCHAR(80)  PRIMARY KEY,
    title                     VARCHAR(160) NOT NULL,
    difficulty                VARCHAR(30)  NOT NULL,
    category                  VARCHAR(60)  NOT NULL,
    language                  VARCHAR(30)  NOT NULL,
    duration                  VARCHAR(30)  NOT NULL,
    prompt                    TEXT         NOT NULL,
    starter_code              TEXT         NOT NULL,
    hint                      TEXT         NOT NULL,
    expected_output_contains  VARCHAR(255) NOT NULL,
    solution                  TEXT         NOT NULL,
    sort_order                INTEGER      NOT NULL DEFAULT 0
);

-- 12. Cheat Sheets (cheatSheets.json)
CREATE TABLE cheat_sheets (
    id          VARCHAR(80)  PRIMARY KEY,
    title       VARCHAR(120) NOT NULL,
    language    VARCHAR(30)  NOT NULL,
    description TEXT         NOT NULL,
    snippet     TEXT         NOT NULL,
    sort_order  INTEGER      NOT NULL DEFAULT 0
);

-- 13. Users & Saved Progress (ready for replacing browser localStorage)
CREATE TABLE users (
    id              BIGSERIAL    PRIMARY KEY,
    name            VARCHAR(120) NOT NULL,
    email           VARCHAR(180) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    role            VARCHAR(30)  NOT NULL DEFAULT 'STUDENT',
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE TABLE user_learning_progress (
    id                      BIGSERIAL    PRIMARY KEY,
    user_id                 BIGINT       NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    path_id                 VARCHAR(50)  NOT NULL REFERENCES learning_paths(id) ON DELETE CASCADE,
    started_lessons         JSONB        NOT NULL DEFAULT '[]'::jsonb,
    completed_lessons       JSONB        NOT NULL DEFAULT '[]'::jsonb,
    completed_projects      JSONB        NOT NULL DEFAULT '[]'::jsonb,
    completed_assessments   JSONB        NOT NULL DEFAULT '[]'::jsonb,
    bookmarked_lessons      JSONB        NOT NULL DEFAULT '[]'::jsonb,
    quiz_scores             JSONB        NOT NULL DEFAULT '{}'::jsonb,
    last_lesson             JSONB,
    updated_at              TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    UNIQUE (user_id, path_id)
);
