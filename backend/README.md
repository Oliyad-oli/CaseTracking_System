# Case-Tracking-Management

Empty project skeleton — folder structure only, ready to build from scratch with your team.

This structure was carried over from a Spring Boot / DDD-style layout (`api`, `application`, `domain`,
`engineadapter`, `persistence`, `observability`, etc.) but contains **no code, no business logic, and
no filing-specific content**. Every folder is currently empty (tracked with a `.gitkeep` placeholder
so Git keeps it after cloning).

## Getting started

1. Clone the repo:
   ```bash
   git clone https://github.com/<your-username>/Case-Tracking-Management.git
   cd Case-Tracking-Management
   ```
2. Delete the `.gitkeep` file inside any folder once you add real files to it.
3. Start building your own `pom.xml`/`build.gradle`, application entry point, controllers,
   use cases, domain models, etc. inside the matching folders.

## Structure

```
src/main/java/com/act/casetracking/
├── api/                # controllers, DTOs, webhooks
├── application/        # use cases, events, outbox, scheduling
├── domain/              # aggregates, models, value objects, services
├── engineadapter/       # external integrations
├── observability/       # audit, filters
├── persistence/         # JPA entities, repositories, adapters
└── config/

src/main/resources/
├── db/migration/
├── db/seed/
└── static/

src/test/java/com/act/casetracking/
├── architecture/
├── integration/
└── unit/

bruno/                   # API client collections (Config, Officer, Portal, environments)
test-data/sanitization/
```
