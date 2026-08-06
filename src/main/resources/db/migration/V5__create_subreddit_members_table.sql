CREATE TABLE subreddit_members (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    user_id BIGINT NOT NULL,

    subreddit_id BIGINT NOT NULL,

    role VARCHAR(20) NOT NULL,

    joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    leaved_at TIMESTAMP NULL,

    muted BOOLEAN DEFAULT FALSE,

    banned BOOLEAN DEFAULT FALSE,

    CONSTRAINT fk_subreddit_members_user
         FOREIGN KEY (user_id)
         REFERENCES users(id),

    CONSTRAINT fk_subreddit_members_subreddit
         FOREIGN KEY (subreddit_id)
         REFERENCES subreddits(id)
);