package com.nc.sinpase.poc.modulith.covoit.audit.domain;

import java.time.Instant;
import java.util.UUID;

public record EventLogEntry(UUID id, String eventType, String payload, Instant occurredAt) {

    public static EventLogEntry of(String eventType, String payload) {
        return new EventLogEntry(UUID.randomUUID(), eventType, payload, Instant.now());
    }
}
