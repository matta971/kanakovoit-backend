package com.nc.sinpase.poc.modulith.covoit.alerts.adapters.in.rest;

import com.nc.sinpase.poc.modulith.covoit.CurrentUserProvider;
import com.nc.sinpase.poc.modulith.covoit.alerts.AlertService;
import com.nc.sinpase.poc.modulith.covoit.alerts.RideAlertView;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/alerts")
class AlertController {

    private final AlertService alertService;
    private final CurrentUserProvider currentUserProvider;

    AlertController(AlertService alertService, CurrentUserProvider currentUserProvider) {
        this.alertService = alertService;
        this.currentUserProvider = currentUserProvider;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    RideAlertView create(@RequestBody @Valid CreateAlertRequest request) {
        return alertService.create(
                currentUserProvider.getUserId(),
                request.from(), request.to(),
                request.dateFrom(), request.dateTo()
        );
    }

    @GetMapping
    List<RideAlertView> myAlerts() {
        return alertService.findByUser(currentUserProvider.getUserId());
    }

    @DeleteMapping("/{alertId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID alertId) {
        alertService.delete(alertId, currentUserProvider.getUserId());
    }
}
