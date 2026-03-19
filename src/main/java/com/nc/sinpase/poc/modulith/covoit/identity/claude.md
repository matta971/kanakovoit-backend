# Module : Identity

Gestion des utilisateurs et des roles. Aucune dependance externe.

## Responsabilite

CRUD utilisateurs, validation telephone (libphonenumber), attribution de roles.
Fournit `UserService`, `UserView`, `UserCredentials` aux autres modules (auth).

## Agregat : User

- Factory : `User.create(email, passwordHash, displayName, phoneNumber)`
- Methodes : `assignRole(Role)`, `recordLogin(Instant)`
- Value objects : `PhoneNumber(dialCode, number)`, `Role(id, name)`
- Enum : `UserStatus { ACTIVE, LOCKED }`

## Ports

- `UserRepository` : save, findById, findByEmail, existsByEmail
- `RoleRepository` : findByName, save

## API publique (consommee par auth)

- `UserService.createUser(CreateUserCommand)` -> `UserView`
- `UserService.findCredentialsByEmail(email)` -> `Optional<UserCredentials>`
- `UserService.findById(userId)` -> `Optional<UserView>`
- `UserService.recordLogin(userId)`

## Tables (V1)

- `users` (id, email, password_hash, display_name, phone_dial_code, phone_number, status, timestamps)
- `roles` (id, name)
- `user_roles` (user_id, role_id)
