package com.nc.sinpase.poc.modulith.covoit.alerts.adapters.in.rest;

import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

record CreateAlertRequest(
        @NotBlank String from,
        @NotBlank String to,
        Instant dateFrom,
        Instant dateTo
) {}
