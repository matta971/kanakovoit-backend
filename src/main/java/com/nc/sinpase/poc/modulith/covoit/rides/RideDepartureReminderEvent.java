package com.nc.sinpase.poc.modulith.covoit.rides;

import org.springframework.modulith.events.Externalized;

import java.time.Instant;
import java.util.UUID;

@Externalized("rides.RideDepartureReminderEvent")
public record RideDepartureReminderEvent(UUID rideId, UUID driverId, String from, String to, Instant departureTime) {}
