package com.nc.sinpase.poc.modulith.covoit.rides;

import com.nc.sinpase.poc.modulith.covoit.rides.domain.Ride;
import com.nc.sinpase.poc.modulith.covoit.rides.domain.RideRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
class DepartureReminderScheduler {

    private static final Logger log = LoggerFactory.getLogger(DepartureReminderScheduler.class);

    private final RideRepository rideRepository;
    private final ApplicationEventPublisher eventPublisher;

    DepartureReminderScheduler(RideRepository rideRepository, ApplicationEventPublisher eventPublisher) {
        this.rideRepository = rideRepository;
        this.eventPublisher = eventPublisher;
    }

    @Scheduled(fixedDelay = 900000) // 15 minutes
    @Transactional(readOnly = true)
    void sendReminders() {
        Instant now = Instant.now();
        Instant reminderWindowStart = now.plus(60, ChronoUnit.MINUTES);
        Instant reminderWindowEnd = now.plus(75, ChronoUnit.MINUTES);

        rideRepository.findScheduledDepartingBetween(reminderWindowStart, reminderWindowEnd)
                .forEach(ride -> {
                    log.info("[REMINDER] Departure reminder for ride {} at {}", ride.getId(), ride.getDepartureTime());
                    eventPublisher.publishEvent(new RideDepartureReminderEvent(
                            ride.getId(), ride.getDriverId(),
                            ride.getFromLocation(), ride.getToLocation(),
                            ride.getDepartureTime()
                    ));
                });
    }
}
