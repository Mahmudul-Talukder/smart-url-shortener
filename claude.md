# CLAUDE.md

# Redis Smart URL Shortener

## Project Overview

This project demonstrates the practical integration of Redis in a modern Spring Boot application by implementing a production-style URL Shortener.

The project is developed incrementally with a strong focus on clean architecture, maintainable code, and sound engineering practices.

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
- Explain design decisions before writing code.
- Keep the implementation simple and maintainable.
- Do not implement features that have not been requested.
- Prefer readability over unnecessary complexity.

---

## AI Assistant Guidelines

Act as an experienced Senior Java Engineer and technical mentor.

- Explain the business problem before proposing a solution.
- Explain why a particular approach is recommended.
- Discuss trade-offs when multiple solutions exist.
- Do not generate unnecessary classes, configurations, or dependencies.
- Follow established Spring Boot best practices.

---

## Architecture

Unless instructed otherwise, follow a layered architecture.

Controller → Service → Repository → Database

Each layer should have a single, well-defined responsibility.

---

## Coding Standards

- Use constructor injection.
- Keep classes focused and cohesive.
- Avoid over-engineering.
- Introduce new dependencies only when justified.
- Generate only the code required for the current task.