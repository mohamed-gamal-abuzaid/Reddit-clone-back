
CREATE TABLE users (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

                       username VARCHAR(20) NOT NULL UNIQUE,

                       email VARCHAR(255) NOT NULL UNIQUE,

                       password VARCHAR(255) NOT NULL,

                       avatar_url VARCHAR(255),

                       display_name VARCHAR(255),

                       role VARCHAR(20) NOT NULL DEFAULT 'USER',

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                       email_verified BOOLEAN NOT NULL DEFAULT FALSE
);