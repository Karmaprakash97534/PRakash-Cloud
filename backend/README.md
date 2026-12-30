# PRakash Cloud Platform API

Initial Spring Boot control-plane API foundation (Java 21, Maven, Spring Boot 3.4.2), with PostgreSQL persistence configuration and Flyway migrations.

## Prerequisites
- JDK 21
- Maven 3.9+
- Docker Compose

## Start local PostgreSQL
From the repository root:

```bash
docker compose up -d postgres
```

The compose file uses a development-only default password. Override `DB_PASSWORD` for local use if needed. Never reuse this value outside a disposable local environment.

## Run the API
From this directory:

```bash
mvn spring-boot:run
```

Database settings can be supplied with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. Flyway applies versioned migrations at startup; Hibernate uses schema validation and does not generate production tables.

## Verify and test
- API health: `GET http://localhost:8080/api/v1/health`
- Actuator health: `GET http://localhost:8080/actuator/health`

```bash
mvn test
mvn verify
```

Tests use an isolated in-memory H2 database through the `test` profile.

## Current scope
The schema currently defines users, tenants and tenant memberships. Registration, login, JWT authentication, authorization filters, project APIs and deployment jobs are not implemented yet. Do not expose this starter API as a production multi-tenant hosting service.
