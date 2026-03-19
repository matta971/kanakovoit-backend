# Module : Rides

Publication, recherche, gestion du cycle de vie des trajets. Aucune dependance externe.

## Responsabilite

Publier des trajets, chercher, annuler, completer. Gerer la capacite (sieges).
Expose `RideCapacityPort` consomme par le module bookings.

## Agregat : Ride

- Factory : `Ride.publish(driverId, from, to, departureTime, totalSeats)`
- Methodes : `cancel(byDriverId)`, `complete(byDriverId)`, `reserveSeat()`, `releaseSeat()`, `assertBookable()`
- Enum : `RideStatus { SCHEDULED, CANCELED, COMPLETED }`
- Optimistic locking via `@Version`

## Ports

- `RideRepository` : save, findById, search, findByDriverId, findScheduledWithDepartureTimeBefore, findScheduledDepartingBetween
- `RideCapacityPort` (interface publique) : reserveSeat, releaseSeat, assertRideBookable, getDriverId, findRideIdsByDriver

## Events publies

- `RidePublishedEvent(rideId, driverId, from, to, departureTime)` -> alerts, notifications, audit
- `RideCanceledEvent(rideId, driverId)` -> notifications, audit
- `RideCompletedEvent(rideId, driverId)` -> notifications, audit, ratings
- `RideDepartureReminderEvent(rideId, driverId, from, to, departureTime)` -> notifications

## Schedulers

- `RideCompletionScheduler` : toutes les 60s, complete les trajets SCHEDULED dont departureTime est passe
- `DepartureReminderScheduler` : toutes les 15min, publie un rappel pour les trajets partant dans 60-75min

## Endpoints REST

| Methode | Path | Description |
|---------|------|-------------|
| POST | /api/rides | Publier un trajet |
| GET | /api/rides | Rechercher (params: from, to, date) |
| GET | /api/rides/{rideId} | Detail d'un trajet |
| GET | /api/driver/me/rides | Mes trajets (conducteur) |
| POST | /api/rides/{rideId}/cancel | Annuler mon trajet |
| POST | /api/rides/{rideId}/complete | Cloturer mon trajet |

## Tables (V3)

- `rides` (id, driver_id, from_location, to_location, departure_time, total_seats, available_seats, status, version, timestamps)
