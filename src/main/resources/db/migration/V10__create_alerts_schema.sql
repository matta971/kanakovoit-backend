-- Module: alerts

CREATE TABLE ride_alerts (
    id            UUID         NOT NULL PRIMARY KEY,
    user_id       UUID         NOT NULL,
    from_location VARCHAR(255) NOT NULL,
    to_location   VARCHAR(255) NOT NULL,
    date_from     TIMESTAMP,
    date_to       TIMESTAMP,
    active        BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at    TIMESTAMP    NOT NULL
);

CREATE INDEX idx_ride_alerts_user_id ON ride_alerts(user_id);
CREATE INDEX idx_ride_alerts_active  ON ride_alerts(active);
