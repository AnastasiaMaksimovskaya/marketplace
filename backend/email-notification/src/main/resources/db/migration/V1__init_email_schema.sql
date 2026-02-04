CREATE TABLE sent_emails (
                             id VARCHAR(255) PRIMARY KEY,
                             user_id VARCHAR(255) NOT NULL,
                             email VARCHAR(255) NOT NULL,
                             type VARCHAR(50) NOT NULL,
                             sent_at TIMESTAMP NOT NULL,
                             status VARCHAR(20) NOT NULL
);
