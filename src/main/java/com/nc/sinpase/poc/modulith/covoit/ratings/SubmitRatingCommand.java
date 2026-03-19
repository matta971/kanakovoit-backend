package com.nc.sinpase.poc.modulith.covoit.ratings;

import java.util.UUID;

public record SubmitRatingCommand(UUID authorId, UUID targetId, UUID rideId, int score, String comment) {}
