package com.nc.sinpase.poc.modulith.covoit.alerts;

import com.nc.sinpase.poc.modulith.covoit.ForbiddenException;
import com.nc.sinpase.poc.modulith.covoit.alerts.domain.RideAlert;
import com.nc.sinpase.poc.modulith.covoit.alerts.domain.RideAlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AlertService {

    private final RideAlertRepository alertRepository;

    public AlertService(RideAlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public RideAlertView create(UUID userId, String from, String to, Instant dateFrom, Instant dateTo) {
        RideAlert alert = RideAlert.create(userId, from, to, dateFrom, dateTo);
        alertRepository.save(alert);
        return toView(alert);
    }

    public void delete(UUID alertId, UUID byUserId) {
        RideAlert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new AlertNotFoundException(alertId));
        if (!alert.getUserId().equals(byUserId)) {
            throw new ForbiddenException("Only the owner can delete an alert");
        }
        alertRepository.deleteById(alertId);
    }

    @Transactional(readOnly = true)
    public List<RideAlertView> findByUser(UUID userId) {
        return alertRepository.findByUserId(userId).stream().map(this::toView).toList();
    }

    @Transactional(readOnly = true)
    public List<RideAlert> findAllActive() {
        return alertRepository.findAllActive();
    }

    private RideAlertView toView(RideAlert a) {
        return new RideAlertView(a.getId(), a.getUserId(), a.getFromLocation(), a.getToLocation(),
                a.getDateFrom(), a.getDateTo(), a.isActive(), a.getCreatedAt());
    }
}
