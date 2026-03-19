package com.nc.sinpase.poc.modulith.covoit.ratings.domain;

import java.time.Instant;
import java.util.UUID;

public class Rating {

    private final UUID id;
    private final UUID authorId;
    private final UUID targetId;
    private final UUID rideId;
    private final int score;
    private final String comment;
    private final Instant createdAt;

    private Rating(UUID id, UUID authorId, UUID targetId, UUID rideId, int score, String comment, Instant createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.targetId = targetId;
        this.rideId = rideId;
        this.score = score;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public static Rating submit(UUID authorId, UUID targetId, UUID rideId, int score, String comment) {
        if (score < 1 || score > 5) throw new IllegalArgumentException("score must be between 1 and 5");
        if (authorId.equals(targetId)) throw new IllegalArgumentException("cannot rate yourself");
        return new Rating(UUID.randomUUID(), authorId, targetId, rideId, score, comment, Instant.now());
    }

    public static Rating reconstitute(UUID id, UUID authorId, UUID targetId, UUID rideId, int score, String comment, Instant createdAt) {
        return new Rating(id, authorId, targetId, rideId, score, comment, createdAt);
    }

    public UUID getId() { return id; }
    public UUID getAuthorId() { return authorId; }
    public UUID getTargetId() { return targetId; }
    public UUID getRideId() { return rideId; }
    public int getScore() { return score; }
    public String getComment() { return comment; }
    public Instant getCreatedAt() { return createdAt; }
}
