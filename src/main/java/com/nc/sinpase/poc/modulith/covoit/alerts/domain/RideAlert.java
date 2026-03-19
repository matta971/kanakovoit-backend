package com.nc.sinpase.poc.modulith.covoit.alerts.domain;

import java.time.Instant;
import java.util.UUID;

public class RideAlert {

    private final UUID id;
    private final UUID userId;
    private final String fromLocation;
    private final String toLocation;
    private final Instant dateFrom;
    private final Instant dateTo;
    private boolean active;
    private final Instant createdAt;

    private RideAlert(UUID id, UUID userId, String fromLocation, String toLocation,
                      Instant dateFrom, Instant dateTo, boolean active, Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
        this.active = active;
        this.createdAt = createdAt;
    }

    public static RideAlert create(UUID userId, String from, String to, Instant dateFrom, Instant dateTo) {
        if (from == null || from.isBlank()) throw new IllegalArgumentException("from must not be blank");
        if (to == null || to.isBlank()) throw new IllegalArgumentException("to must not be blank");
        return new RideAlert(UUID.randomUUID(), userId, from, to, dateFrom, dateTo, true, Instant.now());
    }

    public static RideAlert reconstitute(UUID id, UUID userId, String fromLocation, String toLocation,
                                          Instant dateFrom, Instant dateTo, boolean active, Instant createdAt) {
        return new RideAlert(id, userId, fromLocation, toLocation, dateFrom, dateTo, active, createdAt);
    }

    public void deactivate() {
        this.active = false;
    }

    public boolean matches(String rideFrom, String rideTo, Instant rideDepartureTime) {
        boolean fromMatch = rideFrom.toLowerCase().contains(fromLocation.toLowerCase());
        boolean toMatch = rideTo.toLowerCase().contains(toLocation.toLowerCase());
        if (!fromMatch || !toMatch) return false;
        if (dateFrom != null && rideDepartureTime.isBefore(dateFrom)) return false;
        if (dateTo != null && rideDepartureTime.isAfter(dateTo)) return false;
        return true;
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public String getFromLocation() { return fromLocation; }
    public String getToLocation() { return toLocation; }
    public Instant getDateFrom() { return dateFrom; }
    public Instant getDateTo() { return dateTo; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }
}
