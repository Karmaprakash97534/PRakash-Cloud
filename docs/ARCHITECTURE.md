# PRakash Cloud — Architecture

## 1. Scope
This is the intended MVP architecture, not a deployed production system. Start with a secure control plane and a small app-deployment workflow. Expand into web hosting after workload isolation and operations are validated.

## 2. High-level design
Separate the **control plane** from the **customer workload plane**.

```text
Browser
  |
React + TypeScript dashboards
  |
Spring Boot API -------- PostgreSQL
  |                       | tenants, projects,
  | durable deployment    | deployments, audit
  | job
  v
Isolated build worker --> private image registry
  |
Isolated runtime workload --> reverse proxy --> verified domain
```

The API handles identity, tenant authorization, projects, deployment requests, domains, billing metadata and audit events. Workers build untrusted source in disposable sandboxes. Customer workloads must never execute inside the API process. A durable job table is sufficient for an early prototype; introduce a queue when throughput requires it.

## 3. Backend modules
- `auth`: identity, sessions/tokens, password hashing and account lifecycle.
- `tenants`: organizations, memberships, roles and tenant boundaries.
- `projects`: application metadata and source repository association.
- `deployments`: immutable deployment records and state transitions.
- `builds`: build requests and worker coordination.
- `domains`: ownership verification and routing state.
- `billing`: plans, usage records and payment-provider references.
- `monitoring`: health checks, events and service status.
- `audit`: security-relevant actions and actor attribution.

Keep controllers thin; enforce business rules in services. Use database constraints and transactions to protect invariants.

## 4. Deployment lifecycle
1. Customer authenticates and creates a tenant/project.
2. Customer connects GitHub and selects a repository and branch.
3. API checks authorization and records an immutable deployment request.
4. Worker fetches source with narrowly scoped credentials and builds in a disposable sandbox.
5. Worker publishes an image to a private registry.
6. Runtime starts a resource-limited workload and checks readiness.
7. Edge proxy routes traffic only after the deployment is healthy.
8. API records status, timestamps and log references.

Use explicit states: `QUEUED`, `BUILDING`, `DEPLOYING`, `READY`, `FAILED`, `CANCELLED`. Centralize legal transitions and make retries idempotent.

## 5. Initial data model
Conceptual entities: `User`, `Tenant`, `Membership`, `Project`, `SourceConnection`, `Deployment`, `Domain`, `Plan`, `UsageRecord`, `AuditEvent`.

Every tenant-owned row must be linked to a tenant. Every read and mutation must verify membership and role; never trust a tenant ID from the browser without authorization.

## 6. Security and reliability
- Hash passwords with a modern adaptive password hash; never store plaintext.
- Encrypt provider credentials and secrets at rest; redact them from logs and API responses.
- Use least-privilege GitHub permissions and short-lived credentials where possible.
- Treat repository content, build scripts, archives and images as untrusted input.
- Run builds as non-root with CPU, memory, disk, process and time limits.
- Block workloads from cloud metadata endpoints and internal control-plane networks.
- Apply network/filesystem isolation, image scanning and provenance checks.
- Never mount the Docker socket into customer workloads.
- Enforce tenant isolation, RBAC, rate limits, quotas and audit logging.
- Verify domain ownership before routing; prevent hostname takeover and cross-tenant routing.
- Back up PostgreSQL and test restores; define retention and deletion policies.

A single VPS plus Docker is not automatically a safe multi-tenant hosting platform. Begin with trusted test workloads and obtain a security review before accepting arbitrary public customer code.

## 7. Infrastructure evolution
**Prototype:** isolated development host, Docker, PostgreSQL, reverse proxy and worker. Keep secrets outside Git.

**MVP:** separate control-plane/workload networks, private registry, durable jobs, monitoring, backups, quotas and automated TLS.

**Scale:** multiple worker nodes, scheduler/orchestrator, regional placement, managed databases and disaster recovery.

Coolify may be evaluated as an early deployment engine. Keep PRakash Cloud's customer, billing and authorization model independent so the provider can be replaced.

## 8. Environments
- Local: mock external providers; no production credentials.
- Staging: isolated account/project and synthetic data.
- Production: managed secrets, restricted operators, backups, alerts and change approvals.

Commit only sanitized configuration examples.
