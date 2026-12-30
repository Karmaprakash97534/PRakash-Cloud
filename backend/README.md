# PRakash Cloud Platform API

Spring Boot control-plane API foundation using Java 21, Spring Boot 3.4.2, PostgreSQL and Flyway.

## Prerequisites
- JDK 21
- Maven 3.9+
- Docker Compose

## Start local PostgreSQL
From the repository root:

```bash
docker compose up -d postgres
```

The compose file uses a development-only password. Never reuse it outside a disposable local environment.

## Configure secrets
Copy `.env.example` to your local environment file and set database credentials. Generate a strong JWT signing key:

```bash
openssl rand -base64 32
```

Set the output as `JWT_SECRET_BASE64`. The API intentionally has no built-in JWT secret fallback; startup must fail if the secret is missing or shorter than 32 decoded bytes. Never commit real secrets.

## Run and test
From this directory:

```bash
mvn spring-boot:run
mvn test
mvn verify
```

Flyway applies schema migrations. Hibernate validates the schema rather than creating production tables. Tests use the isolated H2 test profile.

## Authentication endpoints
- `POST /api/v1/auth/register` — creates an account, a starter workspace and an OWNER membership; returns a short-lived JWT access token.
- `POST /api/v1/auth/login` — verifies credentials and returns a short-lived JWT access token.
- Protected endpoints require `Authorization: Bearer <access-token>`.

Registration requires a valid email, display name and password of 12–72 characters. Passwords are stored using BCrypt (work factor 12). Login failures use a generic message. Access tokens expire after 15 minutes by default.

## Security scope and limitations
This is an early authentication foundation, not production-ready identity management:
- JWT signing secret must be provided out-of-band; rotate it through a controlled deployment process.
- Access-token logout currently means discarding the token on the client. Server-side revocation and refresh-token rotation are not implemented.
- Email verification, password reset, MFA, login rate limiting and abuse detection are not implemented.
- Tenant membership is created during registration, but tenant-scoped authorization and resource isolation still need implementation.
- Use TLS, secret management, database backups, monitoring and security review before onboarding real customers.

## Health checks
- `GET /api/v1/health`
- `GET /actuator/health`
