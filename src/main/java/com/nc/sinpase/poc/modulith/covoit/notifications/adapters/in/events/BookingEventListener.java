package com.nc.sinpase.poc.modulith.covoit.notifications.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.bookings.BookingAcceptedEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingCanceledEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRejectedEvent;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRequestedEvent;
import com.nc.sinpase.poc.modulith.covoit.notifications.NotificationService;
import com.nc.sinpase.poc.modulith.covoit.rides.RideCapacityPort;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
class BookingEventListener {

    private final NotificationService notificationService;
    private final RideCapacityPort rideCapacityPort;

    BookingEventListener(NotificationService notificationService, RideCapacityPort rideCapacityPort) {
        this.notificationService = notificationService;
        this.rideCapacityPort = rideCapacityPort;
    }

    @ApplicationModuleListener
    void on(BookingRequestedEvent event) {
        UUID driverId = rideCapacityPort.getDriverId(event.rideId());
        notificationService.notifyUser(driverId, "Nouvelle demande de réservation",
                "Un passager souhaite rejoindre votre trajet");
    }

    @ApplicationModuleListener
    void on(BookingAcceptedEvent event) {
        notificationService.notifyUser(event.passengerId(), "Réservation acceptée",
                "Votre réservation a été acceptée");
    }

    @ApplicationModuleListener
    void on(BookingRejectedEvent event) {
        notificationService.notifyUser(event.passengerId(), "Réservation refusée",
                "Votre réservation a été refusée");
    }

    @ApplicationModuleListener
    void on(BookingCanceledEvent event) {
        UUID driverId = rideCapacityPort.getDriverId(event.rideId());
        notificationService.notifyUser(driverId, "Réservation annulée",
                "Une réservation a été annulée");
    }
}
