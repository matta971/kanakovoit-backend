# Module : Notifications

Envoi de notifications aux utilisateurs. Depend de `rides`, `bookings`, `alerts`.

## Responsabilite

Ecouter les events metier et notifier les utilisateurs concernes.
Actuellement en mode log structure (NotificationService). Prevu : email (Spring Mail) ou push (Firebase FCM).

## Service

- `NotificationService.notifyUser(UUID userId, String subject, String message)`
  - Actuellement : log SLF4J structure
  - TODO : implementer canal reel (email/push)

## Listeners et notifications

| Listener | Event | Destinataire | Message |
|----------|-------|-------------|---------|
| BookingEventListener | BookingRequestedEvent | Conducteur | "Nouvelle demande de reservation" |
| BookingEventListener | BookingAcceptedEvent | Passager | "Reservation acceptee" |
| BookingEventListener | BookingRejectedEvent | Passager | "Reservation refusee" |
| BookingEventListener | BookingCanceledEvent | Conducteur | "Reservation annulee" |
| RideEventListener | RidePublishedEvent | Conducteur | "Trajet publie" |
| RideEventListener | RideCanceledEvent | Tous passagers acceptes | "Trajet annule" |
| RideEventListener | RideCompletedEvent | Conducteur | "Trajet termine" |
| ReminderEventListener | RideDepartureReminderEvent | Conducteur + passagers acceptes | "Rappel de depart" |
| WaitlistEventListener | WaitlistSlotAvailableEvent | Prochain passager en attente | "Place disponible" |
| AlertEventListener | RideAlertMatchedEvent | Utilisateur abonne | "Trajet correspondant trouve" |

## Pas de tables propres, pas d'endpoints REST.
