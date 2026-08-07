CREATE TABLE user_interests (
    user_id BIGINT NOT NULL,
    interest_id BIGINT NOT NULL,

    PRIMARY KEY (user_id, interest_id),

    CONSTRAINT fk_user_interests_user
        FOREIGN KEY (user_id)
        REFERENCES users(id),

    CONSTRAINT fk_user_interests_interest
        FOREIGN KEY (interest_id)
        REFERENCES interests(id)
);