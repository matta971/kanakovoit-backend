# Module : Audit

Journal immuable des evenements metier. Depend de `rides`, `bookings`, `auth`.

## Responsabilite

Persister tous les events metier en base dans une table append-only `event_log`.
Aucun autre module ne depend de audit (dependance unidirectionnelle).

## Service

- `AuditService.record(Object event)` : serialise l'event en JSON (Jackson) et le persiste

## Domaine

- `EventLogEntry(id, eventType, payload, occurredAt)` : record immuable
- `EventLogRepository.save(EventLogEntry)` : port de persistence

## Events enregistres

Via `AuditEventListener` avec `@ApplicationModuleListener` :
- RidePublishedEvent, RideCanceledEvent, RideCompletedEvent
- BookingRequestedEvent, BookingAcceptedEvent, BookingRejectedEvent, BookingCanceledEvent
- UserRegisteredEvent

## Tables (V8)

- `event_log` (id UUID PK, event_type VARCHAR, payload TEXT, occurred_at TIMESTAMP)
- Index sur event_type et occurred_at
- Append-only : pas de UPDATE/DELETE
