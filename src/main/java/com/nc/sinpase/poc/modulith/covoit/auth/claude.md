# Module : Auth

Authentification JWT avec refresh token rotation. Depend de `identity`.

## Responsabilite

Register, login, refresh, logout, logout-all. Publie `UserRegisteredEvent`.

## Agregat : RefreshSession

- Factory : `RefreshSession.create(userId, tokenHash, expiresInSeconds, deviceId, userAgent, ip)`
- Methodes : `revoke()`, `revokeAndReplace(newSessionId)`, `isValid()`

## Ports

- `RefreshSessionRepository` : save, saveAll, findByTokenHash, findActiveByUserId
- `TokenIssuer` : generateAccessToken, getAccessTokenExpirationSeconds, getRefreshTokenExpirationSeconds
- `TokenValidator` : validate(token) -> Optional<Claims>
- Implementation : `JwtTokenProvider` (HMAC-SHA256)

## Events publies

- `UserRegisteredEvent(userId, email, displayName)` -> consomme par audit, notifications

## Endpoints REST

| Methode | Path | Description | Auth |
|---------|------|-------------|------|
| POST | /api/auth/register | Inscription | Non |
| POST | /api/auth/login | Connexion | Non |
| POST | /api/auth/refresh | Renouveler tokens | Non |
| POST | /api/auth/logout | Deconnexion session | Oui |
| POST | /api/auth/logout-all | Deconnexion toutes sessions | Oui |
| GET | /api/me | Profil utilisateur courant | Oui |

## Configuration (application.yaml)

- `app.jwt.secret` : cle HMAC (env var JWT_SECRET)
- `app.jwt.access-token-expiration-seconds` : 900 (15 min)
- `app.jwt.refresh-token-expiration-seconds` : 2592000 (30 jours)

## Tables (V2)

- `refresh_sessions` (id, user_id, refresh_token_hash, created_at, expires_at, revoked_at, replaced_by_session_id, device_id, user_agent, ip)
