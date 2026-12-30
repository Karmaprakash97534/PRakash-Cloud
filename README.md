# PRakash Cloud

**PRakash Cloud** is an India-first cloud hosting and application deployment platform. The initial product direction combines managed web hosting with Git-based application deployment. International expansion is a later phase.

> Status: MVP planning and repository scaffold. This repository does not yet contain a production deployment engine.

## Product goals
- Deploy customer applications from Git repositories.
- Support Java/Spring Boot, Node.js, Python and static web applications in phased releases.
- Provide a dashboard for projects, deployments, logs, domains and billing.
- Offer static web hosting first; evaluate PHP/WordPress after operational controls are proven.
- Isolate customer workloads from the platform control plane.

## Planned technology

| Area | Initial choice |
|---|---|
| Customer/admin UI | React, TypeScript, Vite |
| Platform API | Java 21, Spring Boot |
| Data | PostgreSQL |
| Build/runtime | Docker |
| Source integration | GitHub |
| Edge routing/TLS | Caddy or Nginx |
| Deployment orchestration | Evaluate Coolify initially |
| UI/E2E tests | Playwright |
| Payments | Razorpay (after core flows) |

## Repository layout
- `frontend/` — customer and admin dashboards
- `backend/` — platform API and domain modules
- `deployment/` — container images, compose definitions and worker contracts
- `database/` — schema and migrations
- `tests/` — API and Playwright tests
- `infrastructure/` — environment and operational templates
- `docs/` — architecture, MVP plan, security and operations

## Getting started
This is an initial scaffold. Application services and local development commands will be added with implementation. Read [Architecture](docs/ARCHITECTURE.md) and the [MVP checklist](docs/MVP_CHECKLIST.md).

## Security principles
Never execute customer-provided commands inside the API process. Build and run customer workloads in isolated, resource-limited environments. Keep secrets out of source control and logs. Require tenant authorization on every customer resource.

## Roadmap
1. Foundation: authentication, tenants, projects and audit events.
2. App hosting: GitHub connection, build/deploy worker, logs and redeploy.
3. Domains and TLS.
4. Static web hosting; later evaluate PHP/WordPress.
5. Billing, quotas, backups, monitoring and support.
6. Managed databases and AI website builder as later products.

Do not commit credentials, customer data, private keys or production environment files.
