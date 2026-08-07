CREATE TABLE subreddits (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(255) NOT NULL UNIQUE,

    description VARCHAR(255) NOT NULL,

    avatar_url VARCHAR(255),

    banner_url VARCHAR(255),

    creator_id BIGINT NOT NULL,

    members_count INT DEFAULT 0,

    posts_count INT DEFAULT 0,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    is_private BOOLEAN NOT NULL DEFAULT FALSE,

    CONSTRAINT fk_subreddits_creator
        FOREIGN KEY (creator_id)
        REFERENCES users(id)
);