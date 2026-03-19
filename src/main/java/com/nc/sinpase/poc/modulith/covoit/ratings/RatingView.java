package com.nc.sinpase.poc.modulith.covoit.ratings;

import java.time.Instant;
import java.util.UUID;

public record RatingView(UUID ratingId, UUID authorId, UUID targetId, UUID rideId, int score, String comment, Instant createdAt) {}
