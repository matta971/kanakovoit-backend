package com.nc.sinpase.poc.modulith.covoit.ratings.adapters.out.persistence;

import com.nc.sinpase.poc.modulith.covoit.ratings.domain.Rating;
import com.nc.sinpase.poc.modulith.covoit.ratings.domain.RatingRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
class RatingPersistenceAdapter implements RatingRepository {

    private final SpringDataRatingRepository repo;

    RatingPersistenceAdapter(SpringDataRatingRepository repo) {
        this.repo = repo;
    }

    @Override
    public void save(Rating rating) {
        RatingJpaEntity e = new RatingJpaEntity();
        e.setId(rating.getId());
        e.setAuthorId(rating.getAuthorId());
        e.setTargetId(rating.getTargetId());
        e.setRideId(rating.getRideId());
        e.setScore(rating.getScore());
        e.setComment(rating.getComment());
        e.setCreatedAt(rating.getCreatedAt());
        repo.save(e);
    }

    @Override
    public List<Rating> findByTargetId(UUID targetId) {
        return repo.findByTargetId(targetId).stream().map(this::toDomain).toList();
    }

    @Override
    public List<Rating> findByRideId(UUID rideId) {
        return repo.findByRideId(rideId).stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsByAuthorIdAndRideId(UUID authorId, UUID rideId) {
        return repo.existsByAuthorIdAndRideId(authorId, rideId);
    }

    private Rating toDomain(RatingJpaEntity e) {
        return Rating.reconstitute(e.getId(), e.getAuthorId(), e.getTargetId(), e.getRideId(), e.getScore(), e.getComment(), e.getCreatedAt());
    }
}
