package com.nc.sinpase.poc.modulith.covoit.audit.domain;

public interface EventLogRepository {
    void save(EventLogEntry entry);
}
