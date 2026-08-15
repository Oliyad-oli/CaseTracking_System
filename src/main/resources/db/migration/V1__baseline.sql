-- =====================================================================
-- RCMIS — Ministry of Revenue Case Tracking & Management System
-- V1__baseline.sql  (Phase 3 Foundation)
--
-- Implements the relational schema decided in Phase 2:
--   base/org, case core, assignment/history, notes/docs, correspondence,
--   notifications, reminders, approvals, associations, audit, config.
--
-- BR-003  : unique case_number enforced by unique index
-- BR-011/BR-024 : closed cases immutable at the data layer (trigger)
-- BR-005/BR-007/BR-013/BR-022/BR-026 : append-only history tables
--================================ =====================================
BEGIN;

-- ---------- Extensions ----------
CREATE EXTENSION IF NOT EXISTS pg_trgm;          -- taxpayer-name search index

-- ---------- Enums ----------
CREATE TYPE user_role        AS ENUM ('TAX_OFFICER','SUPERVISOR','MANAGER','SENIOR_MANAGER','COMMISSIONER','SYSTEM_ADMINISTRATOR');
CREATE TYPE security_class   AS ENUM ('PUBLIC','INTERNAL','CONFIDENTIAL','RESTRICTED','HIGHLY_RESTRICTED');
CREATE TYPE case_category    AS ENUM ('COMPLIANCE','AUDIT','OBJECTION','APPEAL','APPEAL_REVIEW','INVESTIGATION','LITIGATION','BANKRUPTCY','DELINQUENCY','DEBT','INTELLIGENCE');
CREATE TYPE case_status      AS ENUM (
    'DRAFT','OPEN','UNASSIGNED','ASSIGNED','PLANNING','FIELD_WORK','UNDER_REVIEW','IN_PROGRESS',
    'EVIDENCE_REVIEW','DRAFT_FINDINGS','PENDING_INFO','DECISION_PREPARED',
    'PENDING_SUPERVISOR_APPROVAL','PENDING_MANAGER_APPROVAL','PENDING_SENIOR_MANAGER_APPROVAL',
    'PENDING_COMMISSIONER_APPROVAL','APPROVED','REJECTED','ESCALATED','READY_FOR_CLOSURE','CLOSED'
);
CREATE TYPE priority_level   AS ENUM ('LOW','MEDIUM','HIGH','CRITICAL');
CREATE TYPE risk_level       AS ENUM ('LOW','MEDIUM','HIGH','CRITICAL');
CREATE TYPE entity_type      AS ENUM ('CORPORATE','INDIVIDUAL','PARTNERSHIP','GOVERNMENT_SOLE','NGO');
CREATE TYPE assignment_mode  AS ENUM ('MANUAL','RULE','SELF');
CREATE TYPE notification_type AS ENUM ('ASSIGNMENT','DEADLINE','APPROVAL_REQUIRED','INFO_REQUESTED','TAXPAYER_RESPONSE','SYSTEM');
CREATE TYPE doc_type         AS ENUM ('EVIDENCE','CORRESPONDENCE','ASSESSMENT','LEGAL_BRIEF','TAXPAYER_SUBMISSION','CLOSURE_NOTICE','SUPPORTING');
CREATE TYPE corr_channel     AS ENUM ('EMAIL','SMS','LETTER','INTERNAL_MEMO');
CREATE TYPE corr_direction   AS ENUM ('OUTGOING','INCOMING');
CREATE TYPE corr_status      AS ENUM ('DRAFT','SENT','DELIVERED','FAILED','RESPONSE_RECEIVED');
CREATE TYPE reminder_status  AS ENUM ('PENDING','DUE_TODAY','OVERDUE','COMPLETED','CANCELLED');
CREATE TYPE remind_freq      AS ENUM ('ONCE','DAILY','WEEKLY');
CREATE TYPE approval_action  AS ENUM ('APPROVED','REQUESTED_INFO','REJECTED','ESCALATED');
CREATE TYPE association_type AS ENUM ('SAME_TAXPAYER','SAME_ISSUE','DEPENDENT_CASE','PRECEDENT_CASE','CONSOLIDATED_CASE','APPEAL_RELATIONSHIP','RELATED_TRANSACTION');

-- -------------------------------------------------------------------------
-- Org & users
-- -------------------------------------------------------------------------
CREATE TABLE org_unit (
    id        UUID PRIMARY KEY,
    code      VARCHAR(20)  NOT NULL UNIQUE,
    name      VARCHAR(120) NOT NULL,
    parent_id UUID         REFERENCES org_unit (id),
    unit_type VARCHAR(40)  NOT NULL,     -- LTO / MTO / Legal / Regional…
    region    VARCHAR(80)
);

CREATE TABLE app_user (
    id                 UUID PRIMARY KEY,
    name               VARCHAR(120) NOT NULL,
    email              VARCHAR(160) NOT NULL UNIQUE,
    password_hash      VARCHAR(255) NOT NULL,
    role               user_role    NOT NULL,
    title              VARCHAR(120),
    unit_id            UUID REFERENCES org_unit (id),
    region             VARCHAR(120),
    capacity_limit     INT  NOT NULL DEFAULT 12,
    active_status      BOOLEAN NOT NULL DEFAULT TRUE,
    security_clearance security_class NOT NULL DEFAULT 'CONFIDENTIAL',
    created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at         TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Case core
-- -------------------------------------------------------------------------
CREATE TABLE case_record (
    id                   UUID PRIMARY KEY,
    case_number          VARCHAR(40) NOT NULL,              -- BR-003 unique below
    title                VARCHAR(220) NOT NULL,
    category             case_category NOT NULL,
    status               case_status  NOT NULL DEFAULT 'DRAFT',
    priority             priority_level NOT NULL DEFAULT 'MEDIUM',
    risk_level           risk_level  NOT NULL DEFAULT 'MEDIUM',
    tin                  VARCHAR(16),
    taxpayer_name        VARCHAR(220) NOT NULL,
    entity_type          entity_type NOT NULL DEFAULT 'CORPORATE',
    reasons              TEXT,
    instructions         TEXT,
    estimated_amount_etb NUMERIC(18,2) NOT NULL DEFAULT 0,
    assessed_amount_etb  NUMERIC(18,2) NOT NULL DEFAULT 0,
    collected_amount_etb NUMERIC(18,2) NOT NULL DEFAULT 0,
    written_off_etb      NUMERIC(18,2) NOT NULL DEFAULT 0,
    refund_amount_etb    NUMERIC(18,2) NOT NULL DEFAULT 0,
    deadline             DATE,
    target_days          INT NOT NULL DEFAULT 45,
    created_by           UUID REFERENCES app_user (id),
    assigning_officer_id UUID REFERENCES app_user (id),
    assigned_officer_id  UUID REFERENCES app_user (id),
    assigned_unit_id     UUID REFERENCES org_unit (id),
    assigned_date        TIMESTAMPTZ,
    assignment_reason    TEXT,
    created_at           TIMESTAMPTZ NOT NULL DEFAULT now(),
    last_activity_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    closed_flag          BOOLEAN NOT NULL DEFAULT FALSE,     -- for read-only guard
    type_specific_data   JSONB  NOT NULL DEFAULT '{}'::jsonb
);
CREATE UNIQUE INDEX uq_case_number ON case_record(case_number);                -- BR-003
CREATE INDEX idx_case_assigned    ON case_record(assigned_officer_id, status);
CREATE INDEX idx_case_assigning   ON case_record(assigning_officer_id, id);
CREATE INDEX idx_case_tin         ON case_record(tin);
CREATE INDEX idx_case_status_cat  ON case_record(status, category);
CREATE INDEX idx_case_created     ON case_record(created_at);
CREATE INDEX idx_case_name_trgm   ON case_record USING gin(taxpayer_name gin_trgm_ops);

-- -------------------------------------------------------------------------
-- BR-011 / BR-024 : closed-case immutability (data layer)
-- -------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION enforce_closed_immutable()
RETURNS TRIGGER AS $$
BEGIN
    IF OLD.status = 'CLOSED' THEN
        RAISE EXCEPTION 'Closed cases are read-only (BR-011 / BR-024): case_number %', OLD.case_number;
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_case_no_modify_closed
BEFORE UPDATE OR DELETE ON case_record
FOR EACH ROW EXECUTE FUNCTION enforce_closed_immutable();

-- -------------------------------------------------------------------------
-- Case type config (SUC-015) + dynamic fields
-- -------------------------------------------------------------------------
CREATE TABLE case_type_config (
    id               UUID PRIMARY KEY,
    code             case_category NOT NULL UNIQUE,
    name             VARCHAR(120) NOT NULL,
    description      TEXT,
    is_active        BOOLEAN NOT NULL DEFAULT TRUE,
    effective_date   DATE NOT NULL,
    version          VARCHAR(20) NOT NULL DEFAULT '1.0',
    default_target_days INT NOT NULL DEFAULT 45,
    field_schema     JSONB NOT NULL DEFAULT '[]'::jsonb   -- mirrors CaseTypeConfig.fields
);
CREATE TABLE case_type_field (
    id           UUID PRIMARY KEY,
    case_type_id UUID NOT NULL REFERENCES case_type_config(id) ON DELETE CASCADE,
    name         VARCHAR(80)  NOT NULL,
    label        VARCHAR(120) NOT NULL,
    field_type   VARCHAR(40)  NOT NULL,
    required     BOOLEAN NOT NULL DEFAULT FALSE,
    options      JSONB,
    sort_order   INT NOT NULL DEFAULT 0
);

-- -------------------------------------------------------------------------
-- State machine (BR-016 / BR-017)
-- -------------------------------------------------------------------------
CREATE TABLE case_status_transition (
    id             UUID PRIMARY KEY,
    case_type_id   UUID NOT NULL REFERENCES case_type_config(id) ON DELETE CASCADE,
    from_status    case_status NOT NULL,
    to_status      case_status NOT NULL,
    requires_reason BOOLEAN NOT NULL DEFAULT FALSE,        -- BR-017
    allowed_role   user_role NOT NULL,
    UNIQUE (case_type_id, from_status, to_status)
);
CREATE TABLE case_type_sla (
    id           UUID PRIMARY KEY,
    case_type_id UUID NOT NULL REFERENCES case_type_config(id) ON DELETE CASCADE,
    stage        VARCHAR(120) NOT NULL,
    sla_hours    INT NOT NULL
);

-- -------------------------------------------------------------------------
-- Assignment & prioritisation history
-- -------------------------------------------------------------------------
CREATE TABLE case_assignment (
    id                UUID PRIMARY KEY,
    case_id           UUID NOT NULL REFERENCES case_record(id),
    assigned_to_user_id UUID NOT NULL REFERENCES app_user(id),
    assigning_user_id UUID REFERENCES app_user(id),
    mode              assignment_mode NOT NULL DEFAULT 'MANUAL',
    reason            VARCHAR(600),
    assigned_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    active_flag       BOOLEAN NOT NULL DEFAULT TRUE        -- one active at a time
);
CREATE INDEX idx_assignment_active_user ON case_assignment(assigned_to_user_id, active_flag); -- workload
CREATE TABLE case_assignment_history (
    id                UUID PRIMARY KEY,
    case_id           UUID NOT NULL REFERENCES case_record(id),
    previous_officer  VARCHAR(120),
    new_officer       VARCHAR(120),
    reason            VARCHAR(600),
    performed_by      UUID REFERENCES app_user(id),
    performed_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE priority_change_log (
    id          UUID PRIMARY KEY,
    case_id     UUID NOT NULL REFERENCES case_record(id),
    old_priority priority_level,
    new_priority priority_level NOT NULL,
    reason      VARCHAR(400) NOT NULL,                   -- BR-007
    changed_by  UUID REFERENCES app_user(id),
    changed_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Notes (BR-014 append-only + edit child)
-- -------------------------------------------------------------------------
CREATE TABLE case_note (
    id              UUID PRIMARY KEY,
    case_id         UUID NOT NULL REFERENCES case_record(id),
    content         TEXT NOT NULL,
    original_content TEXT NOT NULL,
    event_date      DATE,
    recording_date  TIMESTAMPTZ NOT NULL DEFAULT now(),  -- system date
    author_id       UUID REFERENCES app_user(id),
    is_obsolete     BOOLEAN NOT NULL DEFAULT FALSE,
    obsolete_reason TEXT
);
CREATE TABLE case_note_edit (
    id          UUID PRIMARY KEY,
    note_id     UUID NOT NULL REFERENCES case_note(id) ON DELETE CASCADE,
    previous_content TEXT NOT NULL,
    new_content     TEXT NOT NULL,
    reason          TEXT NOT NULL,
    edited_by       UUID REFERENCES app_user(id),
    edited_at       TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Documents (BR-015, classification ACM)
-- -------------------------------------------------------------------------
CREATE TABLE case_document (
    id               UUID PRIMARY KEY,
    case_id          UUID NOT NULL REFERENCES case_record(id),
    name             VARCHAR(255) NOT NULL,
    document_type    doc_type NOT NULL DEFAULT 'SUPPORTING',
    file_type        VARCHAR(10) NOT NULL,
    size_bytes       BIGINT NOT NULL DEFAULT 0,
    security_classification security_class NOT NULL DEFAULT 'INTERNAL',
    uploaded_by      UUID REFERENCES app_user(id),
    version_no       INT NOT NULL DEFAULT 1,
    blob_ref         VARCHAR(500),
    is_latest        BOOLEAN NOT NULL DEFAULT TRUE,
    uploaded_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE document_version (
    id          UUID PRIMARY KEY,
    doc_id      UUID NOT NULL REFERENCES case_document(id) ON DELETE CASCADE,
    version_no  INT NOT NULL,
    blob_ref    VARCHAR(500) NOT NULL,
    uploaded_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Correspondence & notifications (SUC-010, BR-019/020)
-- -------------------------------------------------------------------------
CREATE TABLE correspondence (
    id               UUID PRIMARY KEY,
    case_id          UUID NOT NULL REFERENCES case_record(id),
    reference_no     VARCHAR(40) NOT NULL UNIQUE,
    recipient_name   VARCHAR(180) NOT NULL,
    recipient_address VARCHAR(300),
    template_id      UUID,
    channel          corr_channel  NOT NULL,
    direction        corr_direction NOT NULL DEFAULT 'OUTGOING',
    status           corr_status  NOT NULL DEFAULT 'DRAFT',
    subject          VARCHAR(220) NOT NULL,
    content          TEXT NOT NULL,
    sent_at          TIMESTAMPTZ NOT NULL DEFAULT now(),
    delivered_at     TIMESTAMPTZ
);
CREATE TABLE communication_log (
    id              UUID PRIMARY KEY,
    correspondence_id UUID NOT NULL REFERENCES correspondence(id) ON DELETE CASCADE,
    channel         corr_channel NOT NULL,
    status          corr_status NOT NULL,
    error_detail    TEXT,
    logged_at       TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE case_notification (
    id          UUID PRIMARY KEY,
    user_id     UUID NOT NULL REFERENCES app_user(id),
    case_id     UUID REFERENCES case_record(id) ON DELETE CASCADE,
    type        notification_type NOT NULL DEFAULT 'SYSTEM',
    title       VARCHAR(200) NOT NULL,
    message     TEXT,
    is_read     BOOLEAN NOT NULL DEFAULT FALSE,
    read_at     TIMESTAMPTZ,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_notif_user_unread ON case_notification(user_id, is_read);

-- -------------------------------------------------------------------------
-- Reminders (SUC-009, BR-018)
-- -------------------------------------------------------------------------
CREATE TABLE reminder (
    id               UUID PRIMARY KEY,
    case_id          UUID NOT NULL REFERENCES case_record(id),
    title            VARCHAR(180) NOT NULL,
    description      TEXT,
    due_date         DATE NOT NULL,
    due_time         TIME,
    priority         priority_level NOT NULL DEFAULT 'MEDIUM',
    assigned_to_user_id UUID REFERENCES app_user(id),
    recipient_type   VARCHAR(20) NOT NULL DEFAULT 'OFFICER',
    status           reminder_status NOT NULL DEFAULT 'PENDING',
    remind_frequency remind_freq NOT NULL DEFAULT 'ONCE',
    linked_activity_type VARCHAR(40),
    cancellation_reason TEXT,
    completed_at    TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_reminder_due ON reminder(reminder_status, due_date);

-- -------------------------------------------------------------------------
-- Approvals (SUC-011: BR-021 chain, BR-022 decisions)
-- -------------------------------------------------------------------------
CREATE TABLE approval_chain (
    id              UUID PRIMARY KEY,
    case_type_id    UUID NOT NULL REFERENCES case_type_config(id) ON DELETE CASCADE,
    min_value_etb   NUMERIC(18,2) NOT NULL DEFAULT 0,
    max_value_etb   NUMERIC(18,2),
    risk_level      risk_level,
    ordered_roles   jsonb NOT NULL   -- e.g. ["SUPERVISOR","MANAGER","COMMISSIONER"]
);
CREATE TABLE approval_decision (
    id              UUID PRIMARY KEY,
    case_id         UUID NOT NULL REFERENCES case_record(id),
    chain_id        UUID REFERENCES approval_chain(id),
    level           user_role NOT NULL,
    approver_id     UUID REFERENCES app_user(id),
    approver_name   VARCHAR(120) NOT NULL,
    action          approval_action NOT NULL,
    comments        TEXT NOT NULL,
    next_level      user_role,
    decided_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Associations (SUC-013)
-- -------------------------------------------------------------------------
CREATE TABLE case_association (
    id              UUID PRIMARY KEY,
    source_case_id  UUID NOT NULL REFERENCES case_record(id),
    target_case_id  UUID NOT NULL REFERENCES case_record(id),
    relationship_type association_type NOT NULL,
    notes           VARCHAR(400),
    created_by      UUID REFERENCES app_user(id),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (source_case_id, target_case_id, relationship_type)
);
CREATE TABLE association_history (
    id          UUID PRIMARY KEY,
    association_id UUID NOT NULL REFERENCES case_association(id),
    removal_reason VARCHAR(400),
    removed_by  UUID REFERENCES app_user(id),
    removed_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- -------------------------------------------------------------------------
-- Audit (BR-013/022/026 cross-cutting)
-- -------------------------------------------------------------------------
CREATE TABLE audit_log (
    id           UUID PRIMARY KEY,
    timestamp    TIMESTAMPTZ NOT NULL DEFAULT now(),
    user_id      UUID REFERENCES app_user(id),
    user_role    user_role,
    action       VARCHAR(80) NOT NULL,
    case_id      UUID,
    case_number  VARCHAR(40),
    details      TEXT,
    previous_value VARCHAR(2000),
    new_value    VARCHAR(2000),
    client_ip    VARCHAR(45)
);
CREATE INDEX idx_audit_case ON audit_log(case_id);
CREATE INDEX idx_audit_user ON audit_log(user_id);
CREATE INDEX idx_audit_time ON audit_log(timestamp);

-- -------------------------------------------------------------------------
-- Config (SUC-015, BR-029/030)
-- -------------------------------------------------------------------------
CREATE TABLE assignment_weight_config (
    id                  UUID PRIMARY KEY,
    capacity_weight     NUMERIC(5,2) NOT NULL DEFAULT 0.35,
    specialization_weight NUMERIC(5,2) NOT NULL DEFAULT 0.35,
    region_weight       NUMERIC(5,2) NOT NULL DEFAULT 0.15,
    caseload_mix_weight NUMERIC(5,2) NOT NULL DEFAULT 0.15,
    updated_by          UUID REFERENCES app_user(id),
    updated_at          TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE report_config (
    id          UUID PRIMARY KEY,
    role        user_role NOT NULL,
    unit_ids    UUID[],
    field_visibility JSONB,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- Outbox (async foundation; BR-018/019 dispatch)
CREATE TABLE outbox_event (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_type   VARCHAR(120) NOT NULL,
    aggregate_id UUID,
    payload      JSONB NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    dispatched   BOOLEAN NOT NULL DEFAULT FALSE,
    dispatched_at TIMESTAMPTZ,
    error_message TEXT
);
CREATE INDEX idx_outbox_pending ON outbox_event(dispatched, created_at);

COMMIT;