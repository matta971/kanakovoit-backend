package com.nc.sinpase.poc.modulith.covoit.bookings;

import org.springframework.modulith.events.Externalized;

import java.util.UUID;

@Externalized("bookings.WaitlistSlotAvailableEvent")
public record WaitlistSlotAvailableEvent(UUID rideId, UUID nextPassengerId, UUID bookingRequestId) {}
