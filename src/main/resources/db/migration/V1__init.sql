CREATE TABLE IF NOT EXISTS ufo_sighting (
    id              BIGSERIAL PRIMARY KEY,
    location        VARCHAR(255) NOT NULL,
    sighted_at      TIMESTAMP NOT NULL,
    color           VARCHAR(100) NOT NULL,
    shape           VARCHAR(20)  NOT NULL,
    quantity        INT          NOT NULL CHECK (quantity > 0),
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
