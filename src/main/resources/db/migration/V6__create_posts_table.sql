CREATE TABLE posts (
   id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

   author_id BIGINT NOT NULL,

   title VARCHAR(255) NOT NULL,

   body TEXT NOT NULL,

   vote_score INT DEFAULT 0,

   comment_count INT DEFAULT 0,

   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

   subreddit_id BIGINT NOT NULL,

   CONSTRAINT fk_posts_author
       FOREIGN KEY (author_id)
       REFERENCES users(id),

   CONSTRAINT fk_posts_subreddit
       FOREIGN KEY (subreddit_id)
       REFERENCES subreddits(id)
);