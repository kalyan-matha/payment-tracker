CREATE TABLE payment (
    id          UUID PRIMARY KEY,
    payer_name  VARCHAR(255)                NOT NULL,
    amount      NUMERIC(19, 2)              NOT NULL,
    currency    VARCHAR(3)                  NOT NULL,
    status      VARCHAR(20)                 NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE    NOT NULL
);