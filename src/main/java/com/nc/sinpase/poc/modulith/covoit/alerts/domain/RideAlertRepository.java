package com.nc.sinpase.poc.modulith.covoit.alerts.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RideAlertRepository {

    void save(RideAlert alert);

    Optional<RideAlert> findById(UUID id);

    List<RideAlert> findByUserId(UUID userId);

    List<RideAlert> findAllActive();

    void deleteById(UUID id);
}
