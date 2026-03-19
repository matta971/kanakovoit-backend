package com.nc.sinpase.poc.modulith.covoit.ratings.adapters.in.rest;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

record SubmitRatingRequest(
        @NotNull UUID targetId,
        @NotNull UUID rideId,
        @Min(1) @Max(5) int score,
        String comment
) {}
