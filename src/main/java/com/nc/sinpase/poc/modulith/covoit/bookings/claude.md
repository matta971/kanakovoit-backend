# Module : Bookings

Demandes de reservation de trajets. Depend de `rides` (via RideCapacityPort).

## Responsabilite

Demander, accepter, refuser, annuler des reservations. Gerer la waitlist.
Coordonne avec rides pour reserver/liberer des sieges.

## Agregat : BookingRequest

- Factory : `BookingRequest.request(rideId, passengerId)`
- Methodes : `accept()`, `reject()`, `cancel(byUserId)`, `wasAccepted()`
- Enum : `BookingStatus { REQUESTED, ACCEPTED, REJECTED, CANCELED }`
- Transitions valides : REQUESTED -> ACCEPTED|REJECTED|CANCELED, ACCEPTED -> CANCELED
- Optimistic locking via `@Version`

## Ports

- `BookingRequestRepository` : save, findById, findByPassengerId, findByRideId, findOldestPendingForRide

## Events publies

- `BookingRequestedEvent(bookingRequestId, rideId, passengerId)` -> notifications, audit
- `BookingAcceptedEvent(bookingRequestId, rideId, passengerId)` -> notifications, audit
- `BookingRejectedEvent(bookingRequestId, rideId, passengerId)` -> notifications, audit
- `BookingCanceledEvent(bookingRequestId, rideId, passengerId, wasAccepted)` -> notifications, audit
- `WaitlistSlotAvailableEvent(rideId, nextPassengerId, bookingRequestId)` -> notifications

## Logique waitlist

Quand un passager annule une reservation acceptee :
1. Le siege est libere (via RideCapacityPort)
2. On cherche la plus ancienne demande REQUESTED pour ce trajet
3. Si trouvee -> publie `WaitlistSlotAvailableEvent` pour notifier le passager

## Endpoints REST

| Methode | Path | Description |
|---------|------|-------------|
| POST | /api/rides/{rideId}/booking-requests | Demander une reservation |
| GET | /api/me/bookings | Mes reservations (passager) |
| POST | /api/booking-requests/{id}/cancel | Annuler ma reservation |
| GET | /api/driver/me/booking-requests | Demandes recues (conducteur) |
| POST | /api/driver/me/booking-requests/{id}/accept | Accepter |
| POST | /api/driver/me/booking-requests/{id}/reject | Refuser |

## Tables (V4)

- `booking_requests` (id, ride_id, passenger_id, status, requested_at, decided_at, canceled_at, version, timestamps)
