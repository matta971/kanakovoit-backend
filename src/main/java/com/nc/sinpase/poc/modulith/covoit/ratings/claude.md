# Module : Ratings

Evaluations post-trajet. Depend de `rides`, `bookings`.

## Responsabilite

Permettre aux conducteurs et passagers de se noter mutuellement apres un trajet (1-5 etoiles).
Fournir la note moyenne par utilisateur.

## Agregat : Rating

- Factory : `Rating.submit(authorId, targetId, rideId, score, comment)`
- Validation : score 1-5, impossible de se noter soi-meme
- Immuable apres creation (pas de methodes de mutation)

## Ports

- `RatingRepository` : save, findByTargetId, findByRideId, existsByAuthorIdAndRideId

## Service

- `RatingService.submit(SubmitRatingCommand)` -> `RatingView` (verifie unicite auteur+trajet)
- `RatingService.findByUser(userId)` -> `UserRatingSummary(userId, averageRating, totalRatings, ratings)`
- `RatingService.findByRide(rideId)` -> `List<RatingView>`

## Endpoints REST

| Methode | Path | Description |
|---------|------|-------------|
| POST | /api/ratings | Soumettre une note |
| GET | /api/users/{userId}/ratings | Consulter les notes d'un utilisateur |

## Tables (V9)

- `ratings` (id, author_id, target_id, ride_id, score CHECK 1-5, comment, created_at)
- Index sur target_id, ride_id, author_id
