package com.nc.sinpase.poc.modulith.covoit.alerts;

import java.time.Instant;
import java.util.UUID;

public record RideAlertView(UUID alertId, UUID userId, String from, String to, Instant dateFrom, Instant dateTo, boolean active, Instant createdAt) {}
