package com.nc.sinpase.poc.modulith.covoit.alerts.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.alerts.AlertService;
import com.nc.sinpase.poc.modulith.covoit.alerts.RideAlertMatchedEvent;
import com.nc.sinpase.poc.modulith.covoit.alerts.domain.RideAlert;
import com.nc.sinpase.poc.modulith.covoit.rides.RidePublishedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
class RidePublishedAlertListener {

    private static final Logger log = LoggerFactory.getLogger(RidePublishedAlertListener.class);

    private final AlertService alertService;
    private final ApplicationEventPublisher eventPublisher;

    RidePublishedAlertListener(AlertService alertService, ApplicationEventPublisher eventPublisher) {
        this.alertService = alertService;
        this.eventPublisher = eventPublisher;
    }

    @ApplicationModuleListener
    void on(RidePublishedEvent event) {
        List<RideAlert> activeAlerts = alertService.findAllActive();
        for (RideAlert alert : activeAlerts) {
            if (alert.matches(event.from(), event.to(), event.departureTime())) {
                log.info("[ALERT] Ride {} matches alert {} for user {}",
                        event.rideId(), alert.getId(), alert.getUserId());
                eventPublisher.publishEvent(new RideAlertMatchedEvent(
                        alert.getId(), alert.getUserId(), event.rideId(),
                        event.from(), event.to(), event.departureTime()
                ));
            }
        }
    }
}
