package com.nc.sinpase.poc.modulith.covoit.audit.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface SpringDataEventLogRepository extends JpaRepository<EventLogJpaEntity, UUID> {
}
