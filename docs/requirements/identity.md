
# Identity Module — Requirements

- Status: Approved
- Version: 1.0
- Date: 2026-12-13

## 1. Purpose

The Identity module manages user accounts, authentication
and authenticated sessions for Personal OS.

## 2. Scope

### In Scope
- Initial user provisioning.
- Email/password authentication.
- Login and logout.
- Current-user retrieval.
- Server-side session management.
- Account status management.
- Authorization using authenticated identity.

### Out of Scope
- Public registration.
- Social login.
- OAuth identity providers.
- Multi-factor authentication.
- Email-based password recovery.
- Persistent distributed sessions.

## 3. User Account

Entity: User

Fields:
- id: UUID
- email: VARCHAR(255)
- password_hash: VARCHAR(255)
- display_name: VARCHAR(100)
- status: VARCHAR(20)
- created_at: TIMESTAMPTZ
- updated_at: TIMESTAMPTZ
- last_login_at: TIMESTAMPTZ

Email must be normalized and unique.

Passwords must be securely hashed using BCrypt.

Supported statuses:
- ACTIVE
- DISABLED

## 4. Initial Account Provisioning

The first user is created through a one-time backend
bootstrap mechanism.

Configuration:
- APP_BOOTSTRAP_ENABLED
- BOOTSTRAP_ADMIN_EMAIL
- BOOTSTRAP_ADMIN_PASSWORD
- BOOTSTRAP_ADMIN_DISPLAY_NAME

Bootstrap must:
- Require explicit enablement.
- Create a user only when no users exist.
- Never log credentials.
- Fail safely when configuration is invalid.
- Be disabled after successful setup.

Public registration is not supported.

## 5. Authentication

Authentication uses email and password.

Spring Security validates credentials and creates
a server-side HTTP session.

The browser receives a secure session cookie.

## 6. Session Management

- In-memory session storage initially.
- 30-minute inactivity timeout.
- Session fixation protection.
- Session invalidation on logout.
- HttpOnly cookie.
- SameSite=Lax.
- Secure cookie in production.
- CSRF protection enabled.

## 7. API Requirements

POST /api/v1/auth/login
POST /api/v1/auth/logout
GET  /api/v1/auth/me
GET  /api/v1/auth/csrf

The current-user endpoint returns public user
information only.

## 8. Authorization

- Every personal-data operation requires authentication.
- User identity is obtained from the authenticated
  security context.
- Clients cannot choose or override record ownership.
- Disabled users cannot authenticate.

## 9. Security Requirements

- Never store plaintext passwords.
- Never log passwords or session identifiers.
- Restrict CORS to configured frontend origins.
- Protect state-changing requests against CSRF.
- Apply login rate limiting.
- Use HTTPS in production.
- Do not reveal account existence through login errors.

## 10. Acceptance Criteria

- Initial user can be created through bootstrap.
- Bootstrap cannot create duplicate users.
- Valid credentials establish a session.
- Invalid credentials are rejected.
- Disabled users cannot authenticate.
- Authenticated users can retrieve their profile.
- Logout invalidates the session.
- Unauthenticated requests are rejected.
- Session expiration is enforced.
- CSRF protection works for state-changing requests.
