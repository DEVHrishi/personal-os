
# ADR-003: Identity and Session Authentication

- Status: Accepted
- Date: 2026-12-13

## Context

Personal OS requires user identity and authorization
before implementing personal-data modules.

The initial application is intended for private use.

## Decision

Use email/password authentication with Spring Security
and server-side HTTP sessions.

Create the initial account through a one-time backend
bootstrap using environment variables.

## Key Choices

- UUID user identifiers.
- Normalized unique email.
- BCrypt password hashing.
- ACTIVE and DISABLED account states.
- In-memory sessions initially.
- HttpOnly session cookies.
- CSRF protection.
- 30-minute inactivity timeout.
- No public registration.

## Alternatives Considered

### JWT Authentication

Rejected because independently authenticated
clients and distributed services are not current
requirements.

### External Identity Provider

Rejected because external identity integration
adds unnecessary setup complexity.

### Public Registration

Rejected because the application is initially private.

### Command-line Account Provisioning

Not selected; environment-based bootstrap provides
a simpler initial setup experience.

## Consequences

Positive:
- Simple authentication architecture.
- Centralized security enforcement.
- No unnecessary token infrastructure.
- Clear ownership of personal records.
- Supports future multi-user expansion.

Trade-offs:
- Sessions are lost on backend restart.
- No automated password recovery.
- Requires secure session and CSRF configuration.

## Future Considerations

- Persistent sessions through Spring Session JDBC.
- External OAuth/OIDC integration.
- Multi-factor authentication.
- Account recovery.
- Remote MCP authorization.
