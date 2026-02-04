-- central table users_credential
CREATE TABLE IF NOT EXISTS users_credential (
    user_id            VARCHAR(100) PRIMARY KEY,
    email              VARCHAR(255) NOT NULL UNIQUE,
    password           VARCHAR(255) NOT NULL,
    role               VARCHAR(50)  NOT NULL,
    is_email_verified  BOOLEAN      NOT NULL DEFAULT FALSE,
    status             VARCHAR(50)  NOT NULL,
    provider           VARCHAR(50),

    created_at         TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
    updated_at         TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
    );


CREATE UNIQUE INDEX ux_users_credential_email
    ON users_credential (email);

ALTER TABLE users_credential
ADD CONSTRAINT uq_user_email UNIQUE (email);

-- profile table
CREATE TABLE IF NOT EXISTS profile (
                         user_id            VARCHAR(255) PRIMARY KEY,
                         first_name         VARCHAR(255),
                         middle_name        VARCHAR(255),
                         last_name          VARCHAR(255),
                         email          VARCHAR(255),
                         user_role          VARCHAR(30),
                         CONSTRAINT fk_profile_user
                             FOREIGN KEY (user_id) REFERENCES users_credential(user_id)
);

-- buyer_details
CREATE TABLE IF NOT EXISTS buyer_details (
                               user_id                 VARCHAR(255) PRIMARY KEY,
                               loyalty_card_number     VARCHAR(255),
                               CONSTRAINT fk_buyer_user
                                   FOREIGN KEY (user_id) REFERENCES users_credential(user_id)
);

-- seller_details
CREATE TABLE IF NOT EXISTS seller_details (
                                user_id                    VARCHAR(255) PRIMARY KEY,
                                shop_name                  VARCHAR(255),
                                rate                       DOUBLE PRECISION,
                                CONSTRAINT fk_seller_user
                                    FOREIGN KEY (user_id) REFERENCES users_credential(user_id)
);

CREATE TABLE IF NOT EXISTS outbox_event (
                              id              VARCHAR(100) PRIMARY KEY,
                              aggregate_id    VARCHAR(100) NOT NULL,
                              type            VARCHAR(100) NOT NULL,
                              payload         TEXT NOT NULL,
                              created_at      TIMESTAMP WITH TIME ZONE NOT NULL,
                              status          VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS email_verification_tokens (
    token    VARCHAR(100) PRIMARY KEY,
    user_id            VARCHAR(100) NOT NULL,
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    expires_at      TIMESTAMP WITH TIME ZONE NOT NULL
    );

