package com.nc.sinpase.poc.modulith.covoit.ratings.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

interface SpringDataRatingRepository extends JpaRepository<RatingJpaEntity, UUID> {

    List<RatingJpaEntity> findByTargetId(UUID targetId);

    List<RatingJpaEntity> findByRideId(UUID rideId);

    boolean existsByAuthorIdAndRideId(UUID authorId, UUID rideId);
}
