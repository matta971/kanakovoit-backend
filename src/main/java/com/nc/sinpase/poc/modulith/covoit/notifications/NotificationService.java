package com.nc.sinpase.poc.modulith.covoit.notifications;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void notifyUser(UUID userId, String subject, String message) {
        // TODO: Replace with real email (Spring Mail) or push (Firebase FCM) implementation
        log.info("[NOTIFICATION] To={} | Subject={} | Message={}", userId, subject, message);
    }
}
