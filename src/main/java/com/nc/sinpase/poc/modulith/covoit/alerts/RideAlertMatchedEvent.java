package com.nc.sinpase.poc.modulith.covoit.alerts;

import org.springframework.modulith.events.Externalized;

import java.time.Instant;
import java.util.UUID;

@Externalized("alerts.RideAlertMatchedEvent")
public record RideAlertMatchedEvent(UUID alertId, UUID userId, UUID rideId, String from, String to, Instant departureTime) {}
