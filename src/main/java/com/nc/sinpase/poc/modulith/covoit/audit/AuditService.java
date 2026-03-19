package com.nc.sinpase.poc.modulith.covoit.audit;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nc.sinpase.poc.modulith.covoit.audit.domain.EventLogEntry;
import com.nc.sinpase.poc.modulith.covoit.audit.domain.EventLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuditService {

    private static final Logger log = LoggerFactory.getLogger(AuditService.class);

    private final EventLogRepository eventLogRepository;
    private final ObjectMapper objectMapper;

    public AuditService(EventLogRepository eventLogRepository, ObjectMapper objectMapper) {
        this.eventLogRepository = eventLogRepository;
        this.objectMapper = objectMapper;
    }

    public void record(Object event) {
        String eventType = event.getClass().getSimpleName();
        String payload;
        try {
            payload = objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize event {}", eventType, e);
            payload = "{}";
        }
        eventLogRepository.save(EventLogEntry.of(eventType, payload));
    }
}
