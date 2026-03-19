package com.nc.sinpase.poc.modulith.covoit.ratings.adapters.in.rest;

import com.nc.sinpase.poc.modulith.covoit.CurrentUserProvider;
import com.nc.sinpase.poc.modulith.covoit.ratings.RatingService;
import com.nc.sinpase.poc.modulith.covoit.ratings.RatingView;
import com.nc.sinpase.poc.modulith.covoit.ratings.SubmitRatingCommand;
import com.nc.sinpase.poc.modulith.covoit.ratings.UserRatingSummary;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
class RatingController {

    private final RatingService ratingService;
    private final CurrentUserProvider currentUserProvider;

    RatingController(RatingService ratingService, CurrentUserProvider currentUserProvider) {
        this.ratingService = ratingService;
        this.currentUserProvider = currentUserProvider;
    }

    @PostMapping("/ratings")
    @ResponseStatus(HttpStatus.CREATED)
    RatingView submit(@RequestBody @Valid SubmitRatingRequest request) {
        return ratingService.submit(new SubmitRatingCommand(
                currentUserProvider.getUserId(),
                request.targetId(),
                request.rideId(),
                request.score(),
                request.comment()
        ));
    }

    @GetMapping("/users/{userId}/ratings")
    UserRatingSummary getUserRatings(@PathVariable UUID userId) {
        return ratingService.findByUser(userId);
    }
}
