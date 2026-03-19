package com.nc.sinpase.poc.modulith.covoit.notifications.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRequestView;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingService;
import com.nc.sinpase.poc.modulith.covoit.notifications.NotificationService;
import com.nc.sinpase.poc.modulith.covoit.rides.RideCanceledEvent;
import com.nc.sinpase.poc.modulith.covoit.rides.RideCompletedEvent;
import com.nc.sinpase.poc.modulith.covoit.rides.RidePublishedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
class RideEventListener {

    private final NotificationService notificationService;
    private final BookingService bookingService;

    RideEventListener(NotificationService notificationService, BookingService bookingService) {
        this.notificationService = notificationService;
        this.bookingService = bookingService;
    }

    @ApplicationModuleListener
    void on(RidePublishedEvent event) {
        notificationService.notifyUser(event.driverId(), "Trajet publié",
                "Votre trajet " + event.from() + " → " + event.to() + " a été publié");
    }

    @ApplicationModuleListener
    void on(RideCanceledEvent event) {
        // Notify all accepted passengers
        List<BookingRequestView> bookings = bookingService.findByRide(event.rideId());
        bookings.stream()
                .filter(b -> "ACCEPTED".equals(b.status()))
                .forEach(b -> notificationService.notifyUser(b.passengerId(),
                        "Trajet annulé",
                        "Le trajet a été annulé par le conducteur"));
    }

    @ApplicationModuleListener
    void on(RideCompletedEvent event) {
        notificationService.notifyUser(event.driverId(), "Trajet terminé",
                "Votre trajet a été marqué comme terminé");
    }
}
