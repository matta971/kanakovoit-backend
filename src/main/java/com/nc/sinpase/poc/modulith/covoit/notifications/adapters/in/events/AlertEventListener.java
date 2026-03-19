package com.nc.sinpase.poc.modulith.covoit.notifications.adapters.in.events;

import com.nc.sinpase.poc.modulith.covoit.alerts.RideAlertMatchedEvent;
import com.nc.sinpase.poc.modulith.covoit.notifications.NotificationService;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
class AlertEventListener {

    private final NotificationService notificationService;

    AlertEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @ApplicationModuleListener
    void on(RideAlertMatchedEvent event) {
        notificationService.notifyUser(event.userId(), "Trajet correspondant trouvé",
                "Un trajet " + event.from() + " → " + event.to() + " vient d'être publié et correspond à votre alerte");
    }
}
