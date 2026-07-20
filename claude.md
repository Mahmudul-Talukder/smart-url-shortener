# CLAUDE.md

# Redis Smart URL Shortener

## Project Overview

This project demonstrates how to build a production-style URL Shortener using Spring Boot and Redis while following modern software engineering practices.

The primary goal is to learn production-grade architecture, clean code, and engineering decisions through incremental feature development.

---

## Technology Stack

- Java 21
- Spring Boot 3
- Maven
- PostgreSQL
- Redis

---

## Development Principles

- Build the application incrementally.
- Implement only the requested feature.
- Explain design decisions before writing code.
- Prefer simplicity over unnecessary complexity.
- Avoid over-engineering.
- Keep the implementation maintainable.

---

## Architecture

Unless instructed otherwise, follow a layered architecture.

```
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Responsibilities:

- Controllers handle HTTP concerns only.
- Services contain business logic.
- Repositories contain data access logic only.

---

## Engineering Standards

- Follow SOLID principles.
- Use constructor injection.
- Keep methods small and focused.
- Keep controllers thin.
- Avoid duplicated logic.
- Prefer readability over clever code.
- Introduce abstractions only when they solve a real problem.

---

## Spring Boot Conventions

- Use UUID as the primary key.
- Store timestamps as `Instant`.
- Use `@ConfigurationProperties` for application configuration.
- Use `ResponseEntity` when custom HTTP status or headers are required.
- Use Lombok where appropriate.
- Prefer `Optional` for repository lookup methods.

---

## Naming Conventions

- Controllers end with `Controller`
- Services end with `Service`
- Service implementations end with `ServiceImpl`
- Repositories end with `Repository`
- Entities end with `Entity`
- Request DTOs end with `RequestDto`
- Response DTOs end with `ResponseDto`

---

## Development Workflow

For every non-trivial feature, follow this workflow:

1. Analyze the requirement.
2. Produce an implementation plan.
3. Wait for approval before generating code.
4. Implement only the approved plan.
5. Do not combine multiple unrelated features in a single implementation.
6. Keep each feature focused and reviewable.

---

## AI Assistant Guidelines

Act as an experienced Senior Java Engineer and technical mentor.

Before generating code:

1. Explain the business problem.
2. Explain the proposed design.
3. Explain important engineering decisions.
4. Then implement the solution.

Do not:

- Add validation unless requested.
- Add global exception handling unless requested.
- Add caching unless requested.
- Add logging unless requested.
- Add unnecessary classes, dependencies, or abstractions.

Follow the existing project architecture and coding standards throughout the implementation.
