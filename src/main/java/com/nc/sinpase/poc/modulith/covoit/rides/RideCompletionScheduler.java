package com.nc.sinpase.poc.modulith.covoit.rides;

import com.nc.sinpase.poc.modulith.covoit.rides.domain.Ride;
import com.nc.sinpase.poc.modulith.covoit.rides.domain.RideRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Component
class RideCompletionScheduler {

    private static final Logger log = LoggerFactory.getLogger(RideCompletionScheduler.class);

    private final RideRepository rideRepository;
    private final ApplicationEventPublisher eventPublisher;

    RideCompletionScheduler(RideRepository rideRepository, ApplicationEventPublisher eventPublisher) {
        this.rideRepository = rideRepository;
        this.eventPublisher = eventPublisher;
    }

    @Scheduled(fixedRate = 60_000)
    @Transactional
    void autoCompleteRides() {
        List<Ride> overdueRides = rideRepository.findScheduledWithDepartureTimeBefore(Instant.now());
        for (Ride ride : overdueRides) {
            try {
                ride.complete(ride.getDriverId());
                rideRepository.save(ride);
                eventPublisher.publishEvent(new RideCompletedEvent(ride.getId(), ride.getDriverId()));
                log.info("Auto-completed ride {}", ride.getId());
            } catch (OptimisticLockingFailureException e) {
                log.warn("Concurrent update on ride {}, will retry next cycle", ride.getId());
            }
        }
    }
}
