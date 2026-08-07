CREATE TABLE comments (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    body TEXT NOT NULL,

    vote_score INT DEFAULT 0,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
         ON UPDATE CURRENT_TIMESTAMP,

    author_id BIGINT NOT NULL,

    post_id BIGINT NOT NULL,

    parent_id BIGINT,

    CONSTRAINT fk_comments_author
        FOREIGN KEY (author_id)
        REFERENCES users(id),

    CONSTRAINT fk_comments_post
          FOREIGN KEY (post_id)
          REFERENCES posts(id),

    CONSTRAINT fk_comments_parent
           FOREIGN KEY (parent_id)
           REFERENCES comments(id)
);