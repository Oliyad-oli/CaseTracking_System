# RCMIS Backend — Phase 3 Foundation

**Ministry of Revenue — Case Tracking & Management System (RCMIS)**  
*Backend skeleton built on Java 21 / Spring Boot 3.4 / PostgreSQL 16 / Flyway / Testcontainers.*

## What's here

- **`pom.xml`** — Maven project with Spring Boot Web, Security (JWT), JPA, Flyway, springdoc-openapi, Testcontainers, Actuator
- **`CaseTrackingApplication.java`** — `@SpringBootApplication @EnableScheduling` entry point
- **`application.yml`** — datasource, Flyway, JPA, OpenAPI config, JWT secrets
- **`db/migration/V1__baseline.sql`** — Full Phase 2 relational schema + closed-case immutability trigger (BR-011/BR-024) + seed enums
- **`src/main/java/com/act/casetracking/**`** — layered packages:
  - `domain.event.DomainEvent` — marker interface for outbox events
  - `persistence.jpa.OutboxEventEntity` + `persistence.adapter.OutboxEventRepository` — transactional outbox
  - `application.outbox.OutboxPublisher` + `application.outbox.OutboxDispatcher` — publish + scheduled drain
  - `application.health.HealthCheckController` — `/actuator/health` and `/health`
- **`src/main/resources/application.yml`** — env-overrideable config

## Running locally

```bash
# Ensure PostgreSQL is running locally
createdb rcmis

# Set env (or put in .env):
export DB_URL=jdbc:postgresql://localhost:5432/rcmis
export DB_USER=rcmis
export DB_PASSWORD=rcmis
export JWT_SECRET=rcmis-dev-secret-key-change-me-in-prod-0123456789abcdef

# Run
mvn spring-boot:run
```

The app will start on `http://localhost:8080` with:
- `/actuator/health` / `/health`
- `/swagger-ui.html` (OpenAPI 3 docs)
- `/api/auth/login` (placeholder — real credentials against MOR IdP)

## Development

- `mvn compile` — compiles to `target/classes`
- `mvn flyway:migrate` — applies `V1__baseline.sql` (validate-only)
- `mvn test` — runs Testcontainers integration tests against real Postgres
- `mvn verify` — full lifecycle (compile + test)

## Roadmap

Phases 4–7 will add: full entity JPA repos, service layer, JWT auth controller, complete outbox handlers (reminders/notifications/approvals), and the frontend integration.