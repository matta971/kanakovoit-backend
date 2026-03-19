package com.nc.sinpase.poc.modulith.covoit.ratings.domain;

import java.util.List;
import java.util.UUID;

public interface RatingRepository {

    void save(Rating rating);

    List<Rating> findByTargetId(UUID targetId);

    List<Rating> findByRideId(UUID rideId);

    boolean existsByAuthorIdAndRideId(UUID authorId, UUID rideId);
}
