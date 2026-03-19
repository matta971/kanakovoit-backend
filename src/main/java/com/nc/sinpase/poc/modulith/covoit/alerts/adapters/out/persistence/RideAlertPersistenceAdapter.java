package com.nc.sinpase.poc.modulith.covoit.alerts.adapters.out.persistence;

import com.nc.sinpase.poc.modulith.covoit.alerts.domain.RideAlert;
import com.nc.sinpase.poc.modulith.covoit.alerts.domain.RideAlertRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
class RideAlertPersistenceAdapter implements RideAlertRepository {

    private final SpringDataRideAlertRepository repo;

    RideAlertPersistenceAdapter(SpringDataRideAlertRepository repo) {
        this.repo = repo;
    }

    @Override
    public void save(RideAlert alert) {
        repo.save(toJpa(alert));
    }

    @Override
    public Optional<RideAlert> findById(UUID id) {
        return repo.findById(id).map(this::toDomain);
    }

    @Override
    public List<RideAlert> findByUserId(UUID userId) {
        return repo.findByUserId(userId).stream().map(this::toDomain).toList();
    }

    @Override
    public List<RideAlert> findAllActive() {
        return repo.findByActiveTrue().stream().map(this::toDomain).toList();
    }

    @Override
    public void deleteById(UUID id) {
        repo.deleteById(id);
    }

    private RideAlertJpaEntity toJpa(RideAlert a) {
        RideAlertJpaEntity e = new RideAlertJpaEntity();
        e.setId(a.getId());
        e.setUserId(a.getUserId());
        e.setFromLocation(a.getFromLocation());
        e.setToLocation(a.getToLocation());
        e.setDateFrom(a.getDateFrom());
        e.setDateTo(a.getDateTo());
        e.setActive(a.isActive());
        e.setCreatedAt(a.getCreatedAt());
        return e;
    }

    private RideAlert toDomain(RideAlertJpaEntity e) {
        return RideAlert.reconstitute(e.getId(), e.getUserId(), e.getFromLocation(), e.getToLocation(),
                e.getDateFrom(), e.getDateTo(), e.isActive(), e.getCreatedAt());
    }
}
