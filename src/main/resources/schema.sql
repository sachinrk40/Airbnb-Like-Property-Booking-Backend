DROP TABLE IF EXISTS reviews;
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS property_availability;
DROP TABLE IF EXISTS properties;
DROP TABLE IF EXISTS users;

CREATE TABLE users
(
    id         BIGINT PRIMARY KEY AUTO_INCREMENT,
    name       VARCHAR(100)          NOT NULL,
    email      VARCHAR(150)          NOT NULL UNIQUE,
    role       ENUM ('HOST','GUEST') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE properties
(
    id              BIGINT PRIMARY KEY AUTO_INCREMENT,
    title           VARCHAR(255)   NOT NULL,
    description     TEXT,
    location        VARCHAR(150)   NOT NULL,
    price_per_night DECIMAL(10, 2) NOT NULL,

    host_id         BIGINT         NOT NULL,

    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_property_host
        FOREIGN KEY (host_id)
            REFERENCES users (id)
);

CREATE TABLE property_availability
(
    id             BIGINT PRIMARY KEY AUTO_INCREMENT,

    property_id    BIGINT NOT NULL,

    available_from DATE   NOT NULL,
    available_to   DATE   NOT NULL,

    CONSTRAINT fk_availability_property
        FOREIGN KEY (property_id)
            REFERENCES properties (id)
);

CREATE TABLE bookings
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,

    property_id BIGINT         NOT NULL,

    guest_id    BIGINT         NOT NULL,

    start_date  DATE           NOT NULL,
    end_date    DATE           NOT NULL,

    total_price DECIMAL(12, 2) NOT NULL,

    status      ENUM (
        'REQUESTED',
        'CONFIRMED',
        'CANCELLED',
        'COMPLETED'
        )                      NOT NULL,

    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_booking_property
        FOREIGN KEY (property_id)
            REFERENCES properties (id),

    CONSTRAINT fk_booking_guest
        FOREIGN KEY (guest_id)
            REFERENCES users (id)
);

CREATE TABLE reviews
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,

    property_id BIGINT NOT NULL,

    guest_id    BIGINT NOT NULL,

    rating      INT    NOT NULL,

    comment     TEXT,

    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_review_property
        FOREIGN KEY (property_id)
            REFERENCES properties (id),

    CONSTRAINT fk_review_guest
        FOREIGN KEY (guest_id)
            REFERENCES users (id)
);

CREATE INDEX idx_property_location
    ON properties (location);

CREATE INDEX idx_property_price
    ON properties (price_per_night);

CREATE INDEX idx_booking_dates
    ON bookings (start_date, end_date);

CREATE INDEX idx_review_rating
    ON reviews (rating);