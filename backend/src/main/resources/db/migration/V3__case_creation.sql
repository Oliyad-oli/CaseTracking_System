-- Case Creation Schema

CREATE TABLE case_entity (
    id BIGSERIAL PRIMARY KEY,
    case_number VARCHAR(50) NOT NULL UNIQUE,
    case_type_code VARCHAR(50) NOT NULL REFERENCES case_type(code),
    title VARCHAR(200) NOT NULL,
    tin VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    priority VARCHAR(20),
    assigned_officer_id VARCHAR(50),
    assigning_officer_id VARCHAR(50),
    created_by VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    deadline TIMESTAMPTZ,
    reasons VARCHAR(2000),
    instructions VARCHAR(2000),
    outcome VARCHAR(2000),
    is_draft BOOLEAN NOT NULL DEFAULT FALSE,
    closed_at TIMESTAMPTZ,
    closure_reason VARCHAR(1000),
    dynamic_fields TEXT
);

CREATE TABLE case_attachment (
    id BIGSERIAL PRIMARY KEY,
    case_id BIGINT NOT NULL REFERENCES case_entity(id),
    file_name VARCHAR(255) NOT NULL,
    storage_ref VARCHAR(255) NOT NULL,
    uploaded_by VARCHAR(50) NOT NULL,
    uploaded_at TIMESTAMPTZ NOT NULL,
    doc_type VARCHAR(50)
);

CREATE TABLE case_status_history (
    id BIGSERIAL PRIMARY KEY,
    case_id BIGINT NOT NULL REFERENCES case_entity(id),
    from_status VARCHAR(50),
    to_status VARCHAR(50) NOT NULL,
    changed_by VARCHAR(50) NOT NULL,
    changed_at TIMESTAMPTZ NOT NULL,
    reason VARCHAR(1000)
);

CREATE INDEX idx_case_entity_case_type ON case_entity(case_type_code);
CREATE INDEX idx_case_entity_status ON case_entity(status);
CREATE INDEX idx_case_entity_created_by ON case_entity(created_by);
CREATE INDEX idx_case_entity_tin ON case_entity(tin);
CREATE INDEX idx_case_attachment_case_id ON case_attachment(case_id);
CREATE INDEX idx_case_status_history_case_id ON case_status_history(case_id);