# PRakash Cloud — MVP Development Checklist

Items are planned work, not completed features.

## Phase 0 — Foundation
- [ ] Confirm launch customer segment and supported runtimes.
- [ ] Define plans, quotas and trial limits.
- [ ] Document acceptable-use, privacy, retention and support policies.
- [ ] Add local development instructions and sanitized environment examples.
- [ ] Add CI for backend/frontend builds and tests.
- [ ] Add dependency and secret scanning.

## Phase 1 — Identity and tenants
- [ ] Registration, login, logout and account recovery.
- [ ] Secure password hashing and session/token lifecycle.
- [ ] Tenant creation and membership management.
- [ ] Owner, admin and member roles.
- [ ] Tenant-scoped authorization tests for every resource.
- [ ] Audit events, rate limits and abuse protections.

## Phase 2 — Projects and GitHub
- [ ] Create, list, update and archive projects.
- [ ] Connect GitHub with least-privilege permissions.
- [ ] Encrypt credentials; support disconnect and revocation.
- [ ] Select repository, branch and build settings.
- [ ] Validate webhook signatures and prevent replay.
- [ ] Record exact source commit for each deployment.

## Phase 3 — Build and deploy worker
- [ ] Durable deployment jobs, legal state transitions and idempotency.
- [ ] Worker heartbeat, retry policy and failure recovery.
- [ ] Disposable, non-root, resource-limited build sandbox.
- [ ] Support one runtime first (static site or simple Node.js app).
- [ ] Add Java/Spring Boot after first deployment path is reliable.
- [ ] Private image registry; pin images by digest.
- [ ] Resource-limited runtime and readiness checks.
- [ ] Cancel, redeploy and rollback.
- [ ] Capture logs with redaction and retention limits.

## Phase 4 — Domains and web delivery
- [ ] Project subdomains.
- [ ] Custom-domain ownership verification.
- [ ] Automated TLS provisioning and renewal.
- [ ] Prevent cross-tenant hostname collisions and takeover.
- [ ] Static hosting workflow.
- [ ] Evaluate PHP/WordPress only after isolation, backups and patching are operational.

## Phase 5 — Operations and customer experience
- [ ] Customer dashboard: projects, history, status and logs.
- [ ] Admin dashboard with strict role checks and audit trail.
- [ ] Usage metering and plan quotas.
- [ ] Uptime checks, metrics, alerts and incident runbooks.
- [ ] PostgreSQL backups and demonstrated restore.
- [ ] Support and service-status workflow.

## Phase 6 — Billing and launch readiness
- [ ] Razorpay test-mode integration.
- [ ] Verify payment webhooks and make processing idempotent.
- [ ] Plans, invoices, failed-payment handling and cancellation.
- [ ] Enforce quotas before provisioning resources.
- [ ] Review terms, privacy, refunds and acceptable-use policy.
- [ ] Security review and abuse-response process.
- [ ] Load, recovery and tenant-isolation tests.
- [ ] Staging acceptance test and rollback plan.
- [ ] Public launch only after security and operational gates pass.

## Quality gates
- [ ] Backend unit and integration tests pass.
- [ ] Tenant A cannot access tenant B resources.
- [ ] Playwright smoke tests cover login, project creation and deployment status.
- [ ] Failed builds do not expose secrets or affect other tenants.
- [ ] Worker retry does not create duplicate deployments.
- [ ] Backup restore has been demonstrated.
- [ ] No critical/high unresolved security findings.

## MVP definition of done
A customer can securely create an account and project, connect a repository, deploy a supported sample app, view status/logs, attach a verified domain, and redeploy or roll back. Tenant isolation, resource limits, monitoring, backups and support procedures must be tested before public customer workloads are accepted.
