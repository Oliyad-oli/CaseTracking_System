# Case-Tracking-Management — Backend Build Prompt (for AI coding assistants)

> **How to use this file:** Paste this entire document into Claude Code (or any AI coding agent)
> as the first message in the repo you already pushed (`Case-Tracking-Management`, empty skeleton
> with the `com/act/casetracking` folder layout). Work through it **one phase at a time** — do not
> ask the AI to do all phases in a single pass. At the end of each phase, stop, review the diff,
> run the app, and test the endpoints in Swagger/Postman before saying "continue with Phase N+1."

---

## 0. Role & Context (paste this first, always)

You are a senior backend engineer building a **Case Tracking & Management System** for a tax
authority. The repository already has an empty folder skeleton — **do not restructure it**, fill
it in. Follow the existing layered/hexagonal layout exactly:

```
src/main/java/com/act/casetracking/
├── api/
│   ├── controller/         → REST controllers (thin, no business logic)
│   ├── dto/request/        → request DTOs (validated with jakarta.validation)
│   ├── dto/response/       → response DTOs
│   ├── advice/             → @RestControllerAdvice global exception handler
│   └── webhook/            → inbound webhooks (e.g. notification delivery callbacks)
├── application/
│   ├── usecase/            → one class per use case (application services), grouped by
│   │                          sub-package: cases, assignment, prioritization, enquiry,
│   │                          update, notes, status, reminders, notifications, approval,
│   │                          closure, association, reporting, configuration
│   ├── event/handler/      → domain event listeners (e.g. CaseAssignedHandler)
│   ├── outbox/              → transactional outbox for reliable event/notification publishing
│   ├── port/                → interfaces the domain/application depends on (outbound ports)
│   └── scheduling/          → scheduled jobs (reminder sweeps, SLA/deadline checks)
├── domain/
│   ├── aggregate/           → Case aggregate root and its invariants
│   ├── model/                → entities/records that aren't the aggregate root
│   ├── valueobject/          → CaseId, TIN, Priority, CaseStatus, Money, etc.
│   ├── service/               → pure domain services (e.g. PriorityCalculator)
│   ├── event/                  → domain events (CaseCreated, CaseAssigned, CaseClosed, …)
│   └── exception/              → domain-specific exceptions
├── engineadapter/            → outbound adapters implementing application/port interfaces
│   ├── notification/          → email/SMS/letter senders
│   ├── workflow/               → approval routing / rule engine adapter
│   ├── rule/                    → configurable business-rule evaluation
│   └── shared/                  → shared adapter utilities
├── observability/
│   ├── audit/                  → audit trail writer (who/when/what for every mutation)
│   └── filter/                  → request logging / correlation-id filter
├── persistence/
│   ├── jpa/entity/              → JPA @Entity classes (persistence model, NOT the domain model)
│   ├── jpa/repository/           → Spring Data repositories
│   ├── adapter/                    → repository adapters implementing application/port
│   └── converter/                   → JPA attribute converters (enums, value objects)
└── config/                          → Spring configuration (security, OpenAPI, jackson, etc.)
```

**Rules you must follow throughout:**
1. Controllers call use cases, never repositories directly.
2. Use cases depend only on `application/port` interfaces, never on JPA classes.
3. Domain objects (`domain/aggregate`, `domain/model`) are POJOs with no JPA/Spring annotations.
4. Every mutating endpoint writes an audit record (`observability/audit`) with actor, timestamp,
   case ID, action, and before/after summary.
5. Every list/search endpoint enforces role-based row-level scoping (see §2 Roles) — never trust
   a client-supplied officer ID for "my cases."
6. Every phase must ship with **Swagger-visible, Postman-testable endpoints** and a matching
   test collection — no phase is "done" until it can be manually exercised.
7. Use Java 17+, Spring Boot 3.x, Spring Data JPA, springdoc-openapi (`/swagger-ui.html`),
   Bean Validation, Flyway for migrations (`src/main/resources/db/migration`), and JUnit 5 +
   Mockito + Testcontainers for tests, matching what's already implied by the folder layout.

---

## 1. Business Context (source: BUC & SUC requirement documents)

Case Tracking & Management covers the **creation, assignment, enquiry, processing, approval,
closure, and reporting** of taxpayer cases across multiple case types: **compliance, audit,
objection, appeal, investigation, litigation, bankruptcy, delinquency, debt, and intelligence.**
Case types are configurable — each type has its own extra fields, statuses, and approval rules.

### 1.1 The 10 business use cases (BUC) → 15 system use cases (SUC)

| BUC | Business Use Case | Maps to SUC(s) |
|---|---|---|
| BUC-CTR-001 | Case Creation | SUC-CTR-001 Creating Cases |
| BUC-CTR-002 | Case Assignment & Prioritization | SUC-CTR-002 Manage Case Assignment, SUC-CTR-003 Manage Case Prioritization |
| BUC-CTR-003 | Case Enquiry | SUC-CTR-004 Search Cases, SUC-CTR-005 View Case Details |
| BUC-CTR-004 | Case Processing & Updates | SUC-CTR-006 Update Case Information, SUC-CTR-007 Manage Case Notes & Documents, SUC-CTR-008 Update Case Status |
| BUC-CTR-005 | Reminders & Notifications | SUC-CTR-009 Manage Reminders, SUC-CTR-010 Manage Notifications |
| BUC-CTR-006 | Case Approval | SUC-CTR-011 Review Case |
| BUC-CTR-007 | Case Closure | SUC-CTR-012 Close Case |
| BUC-CTR-008 | Case Association | SUC-CTR-013 Manage Case Association |
| BUC-CTR-009 | Case Reporting | SUC-CTR-014 Generate Reports |
| BUC-CTR-0010 | Case Type & Configuration Management | SUC-CTR-015 Manage Case Configuration |

### 1.2 Roles (consolidate to these for the backend's role model)

| Role | Description |
|---|---|
| `OFFICER` | Can create cases (Initiating Officer), update/add notes/attachments to cases assigned to them, enquire about their own portfolio/assigned cases. |
| `SUPERVISOR` | Can assign/reassign/de-assign cases, set priority, view team workload, first-level approve. |
| `APPROVER` | Can review submitted cases and approve/reject/escalate at a given approval level. A user can hold both SUPERVISOR and APPROVER. |
| `ADMIN` | Configures case types, statuses, fields, validation rules, assignment rules, approval matrices. |
| `SYSTEM` | Internal actor for automated actions (auto-assignment, auto status change, scheduled reminder sweep) — always logged distinctly in the audit trail. |

Taxpayer/Agent is an **external notification recipient only**, not an authenticated backend
role in this phase.

### 1.3 Core entities (derive your JPA + domain model from this)

- **Case** — id, caseNumber (unique, generated), caseType, title, TIN/taxpayer ref, associated
  entities, status, priority, assignedOfficerId, assigningOfficerId, createdBy, createdAt,
  deadline, reasons/instructions, outcome, isDraft, closedAt, closureReason.
- **CaseType** (configurable) — code, name, list of extra fields (dynamic schema), allowed
  statuses, default approval matrix reference.
- **CaseTypeField** — caseTypeId, fieldKey, label, dataType, required flag, validation regex.
- **CaseAttachment** — caseId, fileName, storageRef, uploadedBy, uploadedAt, docType.
- **CaseNote** — caseId, authorId, content, createdAt, updatedAt, struckOut flag.
- **CaseStatusHistory** — caseId, fromStatus, toStatus, changedBy, changedAt, reason.
- **CaseAssignmentHistory** — caseId, assignedTo (officer/team), assignedBy, assignedAt, reason,
  action (ASSIGN/REASSIGN/DEASSIGN).
- **CasePriorityHistory** — caseId, priority, setBy, setAt, basis (rule/manual).
- **Reminder** — caseId, dueAt, note, createdBy, status (PENDING/ACKNOWLEDGED/CANCELLED),
  recurrence/repeat-until-cancelled flag.
- **Notification** — caseId, recipientType (OFFICER/TAXPAYER/AGENT), channel (EMAIL/SMS/LETTER),
  templateId, status (QUEUED/SENT/FAILED), sentAt.
- **ApprovalRequest** — caseId, level, requiredApproverRole, status (PENDING/APPROVED/REJECTED/
  ESCALATED/INFO_REQUESTED), decidedBy, decidedAt, comments.
- **CaseAssociation** — caseIdA, caseIdB, associationReason, createdBy, createdAt.
- **AuditLog** — actorId, actorRole, action, entityType, entityId, timestamp, beforeState,
  afterState, correlationId.

---

## 2. Global Conventions

- **Base path:** `/api/v1`
- **Response envelope:** every response uses a consistent wrapper:
  ```json
  { "success": true, "data": { ... }, "error": null, "timestamp": "..." }
  ```
  Errors:
  ```json
  { "success": false, "data": null, "error": { "code": "CASE_NOT_FOUND", "message": "..." }, "timestamp": "..." }
  ```
- **Pagination:** `?page=0&size=20&sort=createdAt,desc` on every list endpoint; response includes
  `totalElements`, `totalPages`, `page`, `size`.
- **IDs:** Case-facing ID is a human-readable `caseNumber` (e.g. `CTR-2026-000123`); internal
  primary keys are UUIDs.
- **Auth (for this phase):** Spring Security with a simple JWT bearer token containing
  `sub` (userId), `role`, `officerId`. Stub an `/api/v1/auth/login` that issues a token for
  seeded demo users (one per role) — full SSO/identity integration is out of scope for now.
- **OpenAPI:** springdoc-openapi enabled at `/swagger-ui.html` and `/v3/api-docs`; every DTO
  field must have a `@Schema(description = ...)` so Swagger is self-explanatory without reading
  code.
- **Postman:** maintain a `postman/CaseTracking.postman_collection.json` and
  `postman/local.postman_environment.json` at the repo root (this repo's equivalent of the old
  `bruno/` folder). Add one request per endpoint added in a phase, grouped in a folder named
  after the phase.

---

## 3. Phase-by-Phase Build Plan

Work through phases **in order**. Each phase ends with a "Definition of Done" checklist — do not
move on until every box is testable in Swagger UI **and** Postman.

### Phase 0 — Project Bootstrap
**Goal:** a running Spring Boot app with empty layers wired together.
- `pom.xml` (or `build.gradle`) with Spring Web, Spring Data JPA, Validation, Security,
  springdoc-openapi, PostgreSQL driver, Flyway, Lombok, MapStruct, JUnit5, Testcontainers.
- `CaseTrackingApplication.java` main class.
- `application.yml` for `local`, `test`, and `docker` profiles.
- `docker-compose.yml` with a Postgres service.
- Flyway baseline migration `V1__init.sql` (empty schema placeholder).
- Global exception handler skeleton in `api/advice` returning the response envelope from §2.
- `config/OpenApiConfig.java` so Swagger UI loads with title "Case Tracking & Management API".
- **DoD:** `mvn spring-boot:run` starts; `GET /swagger-ui.html` loads with zero endpoints;
  `GET /actuator/health` returns UP.

### Phase 1 — Case Type & Configuration Management (build this before Case Creation)
*(SUC-CTR-015 / BUC-CTR-0010 — do this first because every other phase depends on configurable case types)*
- Entities: `CaseType`, `CaseTypeField`, `CaseStatusDefinition` (per-type allowed statuses),
  `AssignmentRule`, `ApprovalMatrix`.
- Endpoints (ADMIN only):
  - `POST /api/v1/admin/case-types`
  - `GET /api/v1/admin/case-types` / `GET /api/v1/admin/case-types/{code}`
  - `PUT /api/v1/admin/case-types/{code}`
  - `POST /api/v1/admin/case-types/{code}/fields`
  - `POST /api/v1/admin/case-types/{code}/statuses`
  - `POST /api/v1/admin/case-types/{code}/approval-matrix`
- Seed migration with the 10 case types from the requirements: compliance, audit, objection,
  appeal, investigation, litigation, bankruptcy, delinquency, debt, intelligence.
- **DoD:** Swagger shows the admin group; Postman folder "01 - Configuration" creates a case type,
  adds two custom fields, and reads it back.

### Phase 2 — Case Creation (SUC-CTR-001 / BUC-CTR-001)
- `Case` aggregate + `CaseAttachment` + initial `CaseStatusHistory` row on creation.
- Endpoints:
  - `POST /api/v1/cases` (OFFICER) — body includes caseType code, TIN, title, dynamic fields
    map validated against `CaseTypeField`, reasons/instructions, priority (optional), deadline,
    initial attachments (multipart or pre-uploaded file refs), `isDraft` flag.
  - `POST /api/v1/cases/{caseNumber}/submit` — promotes a draft to submitted, generates the
    approval routing per Phase 6 config (if the case type requires approval before work starts).
  - `GET /api/v1/cases/drafts` (OFFICER, own drafts only).
- Business rules to enforce: required fields vary by case type (AF: reject with field-level
  errors); case can be saved as draft (AF3); unique case number generation (BR-005); every
  creation writes an audit entry with officer id + timestamp (BR-006).
- **DoD:** Postman folder "02 - Case Creation" creates a compliance case, an audit case with
  type-specific fields, a draft, and submits the draft; Swagger shows validation error shape for
  a missing required field.

### Phase 3 — Case Assignment & Prioritization (SUC-CTR-002, SUC-CTR-003 / BUC-CTR-002)
- Entities: `CaseAssignmentHistory`, `CasePriorityHistory`, workload projection view.
- Endpoints:
  - `GET /api/v1/officers/{id}/workload` (SUPERVISOR) — open case count, overdue count, by type.
  - `POST /api/v1/cases/{caseNumber}/assign` (SUPERVISOR) — body: officerOrTeamId, manual|rule,
    reason (required for reassignment).
  - `POST /api/v1/cases/{caseNumber}/deassign` (SUPERVISOR) — reason required.
  - `POST /api/v1/cases/assign-batch` (SUPERVISOR) — AF3 batch assignment.
  - `PUT /api/v1/cases/{caseNumber}/priority` (SUPERVISOR) — manual override; also expose
    `application/usecase` logic for automatic priority calculation (age, deadline, amount,
    risk) callable internally on create/update.
- **DoD:** Postman assigns a case manually, reassigns with a reason, de-assigns, runs a batch
  assignment on 3 cases, and sets/overrides priority; Swagger documents the eligibility-failure
  error code (AF4).

### Phase 4 — Case Enquiry (SUC-CTR-004, SUC-CTR-005 / BUC-CTR-003)
- Endpoints:
  - `GET /api/v1/cases` — filters: status, TIN, caseType, assignedOfficer, dateRange, page/size.
    **Row-level security:** an `OFFICER` sees only cases where they are the assigned officer;
    an `ASSIGNING`/`SUPERVISOR` sees only their portfolio (open or closed); enforce via the
    JWT's officerId/role, never a query param.
  - `GET /api/v1/cases/{caseNumber}` — full detail: metadata, status history, notes,
    attachments, correspondence, assignment/priority history (all subject to the same scoping).
- **DoD:** Postman folder has one request per role showing correct scoping (an officer's token
  cannot see another officer's case — assert 403/empty result); Swagger documents all filter
  query params with examples.

### Phase 5 — Case Processing & Updates (SUC-CTR-006/007/008 / BUC-CTR-004)
- Endpoints (assigned OFFICER only, enforced server-side):
  - `PATCH /api/v1/cases/{caseNumber}` — update case attributes/type-specific fields.
  - `POST /api/v1/cases/{caseNumber}/notes`, `PUT /api/v1/cases/{caseNumber}/notes/{noteId}`,
    `POST /api/v1/cases/{caseNumber}/notes/{noteId}/strike-out`.
  - `POST /api/v1/cases/{caseNumber}/attachments`, `GET .../attachments/{id}/download`.
  - `PUT /api/v1/cases/{caseNumber}/status` — validates the transition against
    `CaseStatusDefinition` for that case type; writes `CaseStatusHistory`; triggers configured
    notifications (Phase 6) on certain transitions; supports automatic status change rules
    (`application/scheduling` or `domain/service`) as a documented extension point.
- **DoD:** Postman updates a case, adds/edits/strikes a note, uploads an attachment, and moves a
  case through at least two valid status transitions plus one **invalid** transition that returns
  a 4xx with a clear error code.

### Phase 6 — Reminders & Notifications (SUC-CTR-009, SUC-CTR-010 / BUC-CTR-005)
- Endpoints:
  - `POST /api/v1/cases/{caseNumber}/reminders`, `POST .../reminders/{id}/acknowledge`,
    `POST .../reminders/{id}/cancel`, `GET /api/v1/reminders/my` (due/overdue for the caller).
  - `POST /api/v1/notifications/templates` (ADMIN), `GET /api/v1/notifications/templates`.
  - `GET /api/v1/cases/{caseNumber}/notifications` (delivery history/status).
- `application/scheduling`: a job that sweeps due reminders and re-fires alerts until
  acknowledged/cancelled; `engineadapter/notification` stub adapters for EMAIL/SMS/LETTER that
  just log + persist status `SENT` in this phase (no real provider integration yet).
- **DoD:** Postman creates a reminder due "now" via a fixed test date, triggers the sweep
  endpoint manually (`POST /api/v1/admin/jobs/reminder-sweep` for test purposes), and shows a
  notification record created; Swagger documents the notification status lifecycle.

### Phase 7 — Case Approval (SUC-CTR-011 / BUC-CTR-006)
- Entities: `ApprovalRequest`, multi-level via `ApprovalMatrix` from Phase 1.
- Endpoints:
  - `GET /api/v1/approvals/queue` (APPROVER, filtered to their level/role).
  - `POST /api/v1/cases/{caseNumber}/approvals/{level}/decision` — body: decision
    (APPROVE/REJECT/REQUEST_INFO/ESCALATE), comments. On APPROVE at the final configured level,
    triggers whatever next action the case type defines (e.g. unlock for closure).
- **DoD:** Postman routes a case through two approval levels (approve at level 1, reject at
  level 2 with comments, then re-submit and approve), and shows the queue endpoint scoped by
  approver role.

### Phase 8 — Case Closure (SUC-CTR-012 / BUC-CTR-007)
- Endpoints:
  - `POST /api/v1/cases/{caseNumber}/close` (assigning officer or SUPERVISOR) — body: reason,
    outcome, financial result, final documents. Requires case status/approval preconditions met
    (validate against case type config); sets `closedAt`; archives (soft-flag, don't hard delete).
- **DoD:** Postman closes a case that has completed approval and shows a 409/validation error
  when attempting to close a case still pending approval.

### Phase 9 — Case Association (SUC-CTR-013 / BUC-CTR-008)
- Endpoints:
  - `POST /api/v1/cases/{caseNumber}/associations` — link to another case + reason.
  - `GET /api/v1/cases/{caseNumber}/associations` — consolidated view (linked cases summary).
  - `DELETE /api/v1/cases/{caseNumber}/associations/{linkedCaseNumber}`.
- **DoD:** Postman links two cases and fetches the consolidated view from either side.

### Phase 10 — Case Reporting (SUC-CTR-014 / BUC-CTR-009)
- Endpoints (read-only, aggregation queries — consider a dedicated `application/usecase/reporting`
  + read-optimized projection/query, not the transactional repositories):
  - `GET /api/v1/reports/case-summary?type=&officer=&unit=&from=&to=&status=`
  - `GET /api/v1/reports/performance?type=&officer=&unit=` — actual vs. target aging.
  - `GET /api/v1/reports/workload?officer=&team=`
- **DoD:** Postman pulls a summary report filtered by date range and case type, and a workload
  report for one officer; Swagger documents every filter param.

### Phase 11 — Security & Audit Hardening
- Enforce role checks with `@PreAuthorize` on every controller method (cross-check against §1.2).
- `observability/audit` interceptor/aspect confirmed firing on every mutating endpoint from
  Phases 2–9 (not just the ones it was written for) — do a sweep.
- Add a correlation-id request filter (`observability/filter`) and include it in every audit row
  and error response.
- **DoD:** Postman includes at least one 401 (no token), one 403 (wrong role), and one
  cross-officer scoping test per protected resource; a "get my audit trail" or admin
  `GET /api/v1/admin/audit?caseNumber=` endpoint exists to visually confirm entries exist.

### Phase 12 — Test Suite & API Contract Freeze
- Unit tests for domain services (priority calculation, status-transition validation) — no
  Spring context.
- Use-case (application layer) tests with mocked ports.
- `@SpringBootTest` + Testcontainers Postgres integration tests hitting real controllers for the
  happy path of each phase.
- Export the final Postman collection + environment; regenerate `openapi.json` from
  `/v3/api-docs` and commit it to `docs/openapi.json` so the contract is versioned.
- **DoD:** `mvn test` green; Postman collection runnable end-to-end via Newman
  (`newman run postman/CaseTracking.postman_collection.json -e postman/local.postman_environment.json`)
  with 0 failures.

---

## 4. How You (the AI) Should Work Each Phase

For every phase, respond with, **in this order**:
1. A one-paragraph plan (entities, endpoints, files you'll touch/create).
2. The Flyway migration(s) for that phase.
3. The code, organized by layer (domain → application/port → persistence adapter →
   application/usecase → api/controller+dto), matching the folder structure in §0 exactly —
   do not invent new top-level packages.
4. The Postman requests to add (as JSON you can paste into the collection, or a description of
   exactly what to add by hand).
5. A short manual test script: "open Swagger, call X with body Y, expect Z" for each new endpoint.
6. A "Definition of Done" recap so I can check it off before approving the next phase.

If a requirement is ambiguous, state the assumption you're making and proceed — don't stall the
phase waiting on clarification unless it would make the following phases unbuildable.

---

## 5. First Message To Send

Once you've pasted this whole file, send exactly:

> Read the build prompt above. Confirm your understanding of the folder structure and the 12
> phases, then start **Phase 0 — Project Bootstrap** only.
