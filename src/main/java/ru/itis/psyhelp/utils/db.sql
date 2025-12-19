CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL,
                       name VARCHAR(100)
);

CREATE TABLE psychologists (
                               id BIGSERIAL PRIMARY KEY,
                               user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                               experience TEXT,
                               cost NUMERIC(10, 2),
                               status VARCHAR(20) DEFAULT 'PENDING'
);

CREATE TABLE posts (
                       id BIGSERIAL PRIMARY KEY,
                       content TEXT NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       user_id BIGINT REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE comments (
                          id BIGSERIAL PRIMARY KEY,
                          content TEXT NOT NULL,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          post_id BIGINT REFERENCES posts(id) ON DELETE CASCADE,
                          user_id BIGINT REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE appointments (
                              id BIGSERIAL PRIMARY KEY,
                              user_id BIGINT REFERENCES users(id) ON DELETE CASCADE,
                              psychologist_id BIGINT REFERENCES psychologists(id) ON DELETE CASCADE,
                              appointment_time TIMESTAMP NOT NULL,
                              status VARCHAR(20) DEFAULT 'SCHEDULED'
);

CREATE TABLE specializations (
                                 id BIGSERIAL PRIMARY KEY,
                                 name VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE psychologist_specializations (
                                              psychologist_id BIGINT REFERENCES psychologists(id) ON DELETE CASCADE,
                                              specialization_id BIGINT REFERENCES specializations(id) ON DELETE CASCADE,
                                              PRIMARY KEY (psychologist_id, specialization_id)
);

ALTER TABLE users
    ADD COLUMN avatar_path VARCHAR(255);

ALTER TABLE psychologists
    ADD COLUMN name VARCHAR(255);

ALTER TABLE psychologists
    RENAME COLUMN status to verified;

ALTER TABLE posts
    ADD COLUMN title VARCHAR(255);