CREATE TABLE courses (
    id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL
);

CREATE TABLE profile (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE users_profiles (
    user_id    BIGINT NOT NULL,
    profile_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, profile_id),
    CONSTRAINT fk_users_profiles_user
        FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_users_profiles_profile
        FOREIGN KEY (profile_id) REFERENCES profile (id)
);

CREATE TABLE topics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    created_at DATETIME NOT NULL,
    status VARCHAR(30) NOT NULL,
    author_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    CONSTRAINT fk_topics_author
        FOREIGN KEY (author_id) REFERENCES users (id),
    CONSTRAINT fk_topics_course
        FOREIGN KEY (course_id) REFERENCES courses (id)
);

CREATE TABLE responses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    message TEXT NOT NULL,
    created_at DATETIME NOT NULL,
    solution BOOLEAN NOT NULL DEFAULT FALSE,
    topic_id BIGINT NOT NULL,
    author_id BIGINT NOT NULL,
    CONSTRAINT fk_responses_topic
        FOREIGN KEY (topic_id) REFERENCES topics (id),
    CONSTRAINT fk_responses_author
        FOREIGN KEY (author_id) REFERENCES users (id)
);

CREATE INDEX idx_topics_course ON topics(course_id);
CREATE INDEX idx_topics_author ON topics(author_id);
CREATE INDEX idx_responses_topic ON responses(topic_id);
