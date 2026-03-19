package com.nc.sinpase.poc.modulith.covoit.rides;

import org.springframework.modulith.events.Externalized;

import java.util.UUID;

@Externalized("rides.RideCompletedEvent")
public record RideCompletedEvent(UUID rideId, UUID driverId) {}
