-- Module: ratings

CREATE TABLE ratings (
    id          UUID         NOT NULL PRIMARY KEY,
    author_id   UUID         NOT NULL,
    target_id   UUID         NOT NULL,
    ride_id     UUID         NOT NULL,
    score       INT          NOT NULL CHECK (score >= 1 AND score <= 5),
    comment     TEXT,
    created_at  TIMESTAMP    NOT NULL
);

CREATE INDEX idx_ratings_target_id ON ratings(target_id);
CREATE INDEX idx_ratings_ride_id   ON ratings(ride_id);
CREATE INDEX idx_ratings_author_id ON ratings(author_id);
