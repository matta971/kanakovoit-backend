# Covoit Backend

Application de covoiturage pour la Nouvelle-Caledonie. Monolithe modulaire Spring Boot.

## Stack technique

- **Java 17** / **Spring Boot 4.0.2** / **Spring Modulith 2.0.2**
- **PostgreSQL 16** (Docker Compose) + **Flyway** (migrations V1-V10)
- **ActiveMQ Artemis** embedded (events JMS, pas de broker externe)
- **Spring Security** + **JWT** (jjwt 0.12.6, access 15min, refresh 30j)
- **Lombok** sur les JPA entities uniquement
- **Jackson** pour serialisation JSON

## Architecture

**Monolithe modulaire hexagonal** (DDD) avec 8 modules Spring Modulith :

```
identity (0 dep)       -> auth (identity)
rides (0 dep)          -> bookings (rides) -> ratings (rides, bookings)
                       -> alerts (rides)
                       -> notifications (rides, bookings, alerts)
                       -> audit (rides, bookings, auth)
```

Chaque module suit l'architecture hexagonale :
```
module/
  package-info.java          # @ApplicationModule + allowedDependencies
  *Service.java              # Service applicatif (public)
  *View.java, *Command.java  # DTOs (records publics)
  *Event.java                # Events @Externalized (records publics)
  *Exception.java            # Exceptions metier (publiques)
  domain/
    Aggregate.java           # Agregat DDD (constructeur prive, factory methods)
    Repository.java          # Port (interface publique)
  adapters/
    in/rest/                 # Controllers REST (package-private)
    in/events/               # Listeners @ApplicationModuleListener (package-private)
    out/persistence/         # JPA entities + Spring Data repos + adapters (package-private)
    out/security/            # Adapters securite (package-private)
```

## Conventions

- **Agregats** : constructeur prive, `create()`/`publish()`/`submit()` + `reconstitute()`, pas de Lombok
- **JPA entities** : `@Getter @Setter @NoArgsConstructor` Lombok, package-private
- **Events** : records avec `@Externalized("module.EventName")`, publies via `ApplicationEventPublisher`
- **Persistence adapters** : package-private `@Component` implementant l'interface domaine
- **Controllers** : package-private, injectent `CurrentUserProvider` pour l'utilisateur courant
- **Exceptions** : gerees dans `GlobalExceptionHandler` (package racine)
- **Optimistic locking** : `@Version` JPA, `OptimisticLockingFailureException` -> `ConcurrentUpdateException`

## Commandes

```bash
# Compiler
powershell -Command "./mvnw.cmd compile"

# Lancer les tests
powershell -Command "./mvnw.cmd test"

# Demarrer (necessite PostgreSQL + variables JWT_SECRET, DB_PASSWORD)
powershell -Command "./mvnw.cmd spring-boot:run"

# Docker PostgreSQL
docker compose up -d
```

## Classes partagees (package racine)

- `CurrentUserProvider` : interface pour obtenir l'utilisateur authentifie (UUID + roles)
- `GlobalExceptionHandler` : `@RestControllerAdvice` centralise
- `ErrorResponse` : record standard `(errorCode, message, details, traceId)`
- `ForbiddenException`, `ConcurrentUpdateException` : exceptions transversales

## Events et queues Artemis

Tous les events sont des records `@Externalized` publies apres commit via Spring Modulith Events JPA :
- `rides.*` : RidePublishedEvent, RideCanceledEvent, RideCompletedEvent, RideDepartureReminderEvent
- `bookings.*` : BookingRequestedEvent, BookingAcceptedEvent, BookingRejectedEvent, BookingCanceledEvent, WaitlistSlotAvailableEvent
- `auth.*` : UserRegisteredEvent
- `alerts.*` : RideAlertMatchedEvent

## Chaque module contient un `claude.md` avec son contexte detaille.
