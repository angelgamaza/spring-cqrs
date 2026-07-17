----------------------------------------------------
-- Extensions
----------------------------------------------------
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-----------------------------------------------------------------------------
-- Tables
-----------------------------------------------------------------------------

-- Country
CREATE TABLE country
(
    id   UUID DEFAULT uuid_generate_v4() NOT NULL,
    name VARCHAR(64)                     NOT NULL,
    code VARCHAR(2)                      NOT NULL,
    CONSTRAINT pk_country PRIMARY KEY (id),
    CONSTRAINT uk_country_name UNIQUE (name),
    CONSTRAINT uk_country_code UNIQUE (code)
);

-- Rider
CREATE TABLE rider
(
    id            UUID DEFAULT uuid_generate_v4() NOT NULL,
    name          VARCHAR(128)                    NOT NULL,
    number        INTEGER                         NOT NULL,
    championships INTEGER,
    country_id    UUID                            NOT NULL,
    CONSTRAINT pk_rider PRIMARY KEY (id),
    CONSTRAINT uk_rider_name UNIQUE (name),
    CONSTRAINT fk_rider_country FOREIGN KEY (country_id) REFERENCES country (id)
        MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE CASCADE
);
