package com.nc.sinpase.poc.modulith.covoit.ratings;

import com.nc.sinpase.poc.modulith.covoit.ratings.domain.Rating;
import com.nc.sinpase.poc.modulith.covoit.ratings.domain.RatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class RatingService {

    private final RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public RatingView submit(SubmitRatingCommand command) {
        if (ratingRepository.existsByAuthorIdAndRideId(command.authorId(), command.rideId())) {
            throw new IllegalArgumentException("You have already rated this ride");
        }
        Rating rating = Rating.submit(command.authorId(), command.targetId(), command.rideId(), command.score(), command.comment());
        ratingRepository.save(rating);
        return toView(rating);
    }

    @Transactional(readOnly = true)
    public UserRatingSummary findByUser(UUID userId) {
        List<Rating> ratings = ratingRepository.findByTargetId(userId);
        double average = ratings.stream().mapToInt(Rating::getScore).average().orElse(0.0);
        return new UserRatingSummary(userId, average, ratings.size(), ratings.stream().map(this::toView).toList());
    }

    @Transactional(readOnly = true)
    public List<RatingView> findByRide(UUID rideId) {
        return ratingRepository.findByRideId(rideId).stream().map(this::toView).toList();
    }

    private RatingView toView(Rating r) {
        return new RatingView(r.getId(), r.getAuthorId(), r.getTargetId(), r.getRideId(), r.getScore(), r.getComment(), r.getCreatedAt());
    }
}
