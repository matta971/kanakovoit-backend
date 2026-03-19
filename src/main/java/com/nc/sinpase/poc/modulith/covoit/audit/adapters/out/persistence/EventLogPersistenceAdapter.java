package com.nc.sinpase.poc.modulith.covoit.audit.adapters.out.persistence;

import com.nc.sinpase.poc.modulith.covoit.audit.domain.EventLogEntry;
import com.nc.sinpase.poc.modulith.covoit.audit.domain.EventLogRepository;
import org.springframework.stereotype.Component;

@Component
class EventLogPersistenceAdapter implements EventLogRepository {

    private final SpringDataEventLogRepository repo;

    EventLogPersistenceAdapter(SpringDataEventLogRepository repo) {
        this.repo = repo;
    }

    @Override
    public void save(EventLogEntry entry) {
        EventLogJpaEntity entity = new EventLogJpaEntity();
        entity.setId(entry.id());
        entity.setEventType(entry.eventType());
        entity.setPayload(entry.payload());
        entity.setOccurredAt(entry.occurredAt());
        repo.save(entity);
    }
}
