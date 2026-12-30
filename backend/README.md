# PRakash Cloud Platform API

Initial Spring Boot control-plane API foundation (Java 21, Maven, Spring Boot 3.4.2).

## Prerequisites
- JDK 21
- Maven 3.9+

## Run locally
From this directory:

```bash
mvn spring-boot:run
```

## Verify
- API health: `GET http://localhost:8080/api/v1/health`
- Actuator health: `GET http://localhost:8080/actuator/health`

## Test and package
```bash
mvn test
mvn package
```

## Current scope
This milestone provides application startup, basic health reporting and container packaging. Authentication, tenant authorization, PostgreSQL persistence, deployment jobs and customer workloads are not implemented yet. Do not expose this starter API as a production multi-tenant hosting service.
