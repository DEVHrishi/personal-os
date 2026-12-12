
# Personal OS — Engineering Guidelines

## Project Overview
Personal OS is a private personal management application.
It supports habits, goals, tasks, journaling, learning,
finance and other personal workflows.

## Technology Stack
- Frontend: Angular + TypeScript
- Backend: Java 21 + Spring Boot
- Database: PostgreSQL
- Database migrations: Flyway
- API: REST
- Architecture: Modular monolith
- Deployment: Docker-based

## Architecture Principles
- Prefer simple, maintainable solutions.
- Use a modular monolith; do not introduce microservices.
- Keep frontend and backend independently buildable.
- Keep controllers thin.
- Place business logic in domain/application services.
- Use DTOs for API boundaries.
- Validate inputs at system boundaries.
- Enforce business invariants in the backend.
- Use database constraints for data integrity.
- Use Flyway for schema changes.
- Never modify historical records without an explicit requirement.

## Development Standards
- Write tests for business logic.
- Prefer readable code over clever abstractions.
- Avoid unnecessary dependencies.
- Handle errors explicitly.
- Document non-obvious architectural decisions.
- Do not introduce infrastructure without a demonstrated need.

## Security
- Never commit credentials, API keys or secrets.
- Validate and authorize all write operations.
- Do not expose database access directly to clients.
- Protect personal and financial information.

## AI Coding Guidelines
- Understand the existing architecture before modifying code.
- Explain significant design decisions.
- Do not rewrite unrelated modules.
- Do not silently introduce new technologies.
- Run relevant tests after changes.
- Report what was changed and what remains unverified.
