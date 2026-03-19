package com.nc.sinpase.poc.modulith.covoit.notifications.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.bookings.BookingRequestView;
import com.nc.sinpase.poc.modulith.covoit.bookings.BookingService;
import com.nc.sinpase.poc.modulith.covoit.notifications.NotificationService;
import com.nc.sinpase.poc.modulith.covoit.rides.RideDepartureReminderEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
class ReminderEventListener {

    private final NotificationService notificationService;
    private final BookingService bookingService;

    ReminderEventListener(NotificationService notificationService, BookingService bookingService) {
        this.notificationService = notificationService;
        this.bookingService = bookingService;
    }

    @ApplicationModuleListener
    void on(RideDepartureReminderEvent event) {
        String message = "Rappel : votre trajet " + event.from() + " → " + event.to() + " part bientôt";

        // Notify driver
        notificationService.notifyUser(event.driverId(), "Rappel de départ", message);

        // Notify all accepted passengers
        List<BookingRequestView> bookings = bookingService.findByRide(event.rideId());
        bookings.stream()
                .filter(b -> "ACCEPTED".equals(b.status()))
                .forEach(b -> notificationService.notifyUser(b.passengerId(), "Rappel de départ", message));
    }
}
