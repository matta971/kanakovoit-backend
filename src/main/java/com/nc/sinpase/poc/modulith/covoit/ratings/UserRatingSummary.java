package com.nc.sinpase.poc.modulith.covoit.ratings;

import java.util.List;
import java.util.UUID;

public record UserRatingSummary(UUID userId, double averageRating, int totalRatings, List<RatingView> ratings) {}
