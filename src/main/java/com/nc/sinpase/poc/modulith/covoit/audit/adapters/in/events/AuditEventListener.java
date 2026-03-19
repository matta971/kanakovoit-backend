package com.nc.sinpase.poc.modulith.covoit.audit.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.audit.AuditService;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingAcceptedEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingCanceledEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRejectedEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRequestedEvent;
import com.nc.sinpase.poc.modulith.covoit.rides.RideCanceledEvent;
import com.nc.sinpase.poc.modulith.covoit.rides.RideCompletedEvent;
import com.nc.sinpase.poc.modulith.covoit.rides.RidePublishedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
class AuditEventListener {

    private final AuditService auditService;

    AuditEventListener(AuditService auditService) {
        this.auditService = auditService;
    }

    @ApplicationModuleListener
    void on(RidePublishedEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(RideCanceledEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(RideCompletedEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(BookingRequestedEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(BookingAcceptedEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(BookingRejectedEvent event) { auditService.record(event); }

    @ApplicationModuleListener
    void on(BookingCanceledEvent event) { auditService.record(event); }
}
