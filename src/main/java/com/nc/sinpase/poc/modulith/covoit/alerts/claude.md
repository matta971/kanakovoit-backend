# Module : Alerts

Abonnements aux alertes de trajets. Depend de `rides`.

## Responsabilite

Permettre aux utilisateurs de s'abonner a des alertes : quand un trajet correspondant
est publie, ils recoivent une notification. Matching geographique simplifie (substring case-insensitive).

## Agregat : RideAlert

- Factory : `RideAlert.create(userId, from, to, dateFrom, dateTo)`
- Methodes : `deactivate()`, `matches(rideFrom, rideTo, rideDepartureTime)`
- Matching : substring case-insensitive sur from/to + filtre date optionnel

## Ports

- `RideAlertRepository` : save, findById, findByUserId, findAllActive, deleteById

## Events

- Consomme : `RidePublishedEvent` (via `RidePublishedAlertListener`)
- Publie : `RideAlertMatchedEvent(alertId, userId, rideId, from, to, departureTime)` -> notifications

## Endpoints REST

| Methode | Path | Description |
|---------|------|-------------|
| POST | /api/alerts | Creer une alerte |
| GET | /api/alerts | Lister mes alertes |
| DELETE | /api/alerts/{alertId} | Supprimer une alerte |

## Tables (V10)

- `ride_alerts` (id, user_id, from_location, to_location, date_from, date_to, active, created_at)
- Index sur user_id et active
