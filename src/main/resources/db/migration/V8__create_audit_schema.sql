-- Module: audit

CREATE TABLE event_log (
    id          UUID         NOT NULL PRIMARY KEY,
    event_type  VARCHAR(255) NOT NULL,
    payload     TEXT         NOT NULL,
    occurred_at TIMESTAMP    NOT NULL
);

CREATE INDEX idx_event_log_event_type  ON event_log(event_type);
CREATE INDEX idx_event_log_occurred_at ON event_log(occurred_at);
