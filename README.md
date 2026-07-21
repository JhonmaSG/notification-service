# Notification Center

Notification Center is a personal learning project focused on building a complete full-stack application following modern software engineering practices.

The project is developed as a monorepo and is divided into two independent applications:

- **notification-service**: Backend REST API built with Java and Spring Boot using Hexagonal Architecture.
- **notification-ui**: Frontend application built with Angular.

The objective is to progressively implement a notification management system while applying clean architecture principles, domain-driven design concepts, RESTful APIs, frontend integration and software development best practices.

## Technologies

### Backend

- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Maven
- Docker

### Frontend

- Angular
- TypeScript
- RxJS
- Reactive Forms

## Repository Structure

```
notification-center
├── notification-service
└── notification-ui
```

## Current Status

Current implementation includes:

- Notification creation endpoint (POST)
- PostgreSQL persistence
- Hexagonal Architecture
- Angular application setup
- Notification creation form
- Backend and frontend integration

Additional features will be incorporated incrementally as the project evolves.

## Purpose

This repository is intended for educational purposes and continuous learning, emphasizing clean code, maintainable architecture and industry-standard development practices.
