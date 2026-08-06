CREATE TABLE votes (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    user_id BIGINT NOT NULL,

    post_id BIGINT,

    comment_id BIGINT,

    vote_type VARCHAR(20) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_votes_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),

    CONSTRAINT fk_votes_post
        FOREIGN KEY (post_id)
        REFERENCES posts(id),

    CONSTRAINT fk_votes_comment
        FOREIGN KEY (comment_id)
        REFERENCES comments(id),

    CONSTRAINT uq_user_post_vote
        UNIQUE (user_id, post_id),

    CONSTRAINT uq_user_comment_vote
        UNIQUE (user_id, comment_id)
);