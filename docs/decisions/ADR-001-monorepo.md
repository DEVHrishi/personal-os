
# ADR-001: Use a Monorepo

- Status: Accepted
- Date: 2026-12-12

## Context

Personal OS has a separate Angular frontend and
Spring Boot backend. Both are developed and maintained
by one developer.

## Decision

Use a single Git repository containing frontend,
backend, documentation and infrastructure.

Frontend and backend retain independent build
configurations and deployment processes.

## Consequences

Positive:
- Coordinated changes in a single commit.
- Easier local development.
- Centralized documentation.
- Simpler project management.

Trade-offs:
- Repository history contains both applications.
- CI pipelines need to target the relevant application.
- Repository access cannot be independently restricted
  by application.

## Alternatives Considered

1. Separate frontend and backend repositories.
2. Monorepo with independent application builds.

Selected: Option 2.
