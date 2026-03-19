package com.nc.sinpase.poc.modulith.covoit.notifications.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.bookings.WaitlistSlotAvailableEvent;
import com.nc.sinpase.poc.modulith.covoit.notifications.NotificationService;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
class WaitlistEventListener {

    private final NotificationService notificationService;

    WaitlistEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @ApplicationModuleListener
    void on(WaitlistSlotAvailableEvent event) {
        notificationService.notifyUser(event.nextPassengerId(),
                "Place disponible",
                "Une place s'est libérée sur un trajet qui vous intéresse. Le conducteur peut maintenant accepter votre réservation.");
    }
}
