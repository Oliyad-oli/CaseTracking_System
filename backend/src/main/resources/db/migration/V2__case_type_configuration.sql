-- Case Type & Configuration Management Schema

CREATE TABLE case_type (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE case_type_field (
    id BIGSERIAL PRIMARY KEY,
    case_type_code VARCHAR(50) NOT NULL REFERENCES case_type(code),
    field_key VARCHAR(100) NOT NULL,
    label VARCHAR(200) NOT NULL,
    data_type VARCHAR(50) NOT NULL,
    required BOOLEAN NOT NULL DEFAULT FALSE,
    validation_regex VARCHAR(500),
    sort_order INT NOT NULL DEFAULT 0
);

CREATE TABLE case_status_definition (
    id BIGSERIAL PRIMARY KEY,
    case_type_code VARCHAR(50) NOT NULL REFERENCES case_type(code),
    status_code VARCHAR(50) NOT NULL,
    status_name VARCHAR(100) NOT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    initial_status BOOLEAN NOT NULL DEFAULT FALSE,
    terminal_status BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE approval_matrix (
    id BIGSERIAL PRIMARY KEY,
    case_type_code VARCHAR(50) NOT NULL REFERENCES case_type(code),
    level INT NOT NULL,
    required_approver_role VARCHAR(50) NOT NULL,
    description VARCHAR(500)
);

CREATE TABLE assignment_rule (
    id BIGSERIAL PRIMARY KEY,
    case_type_code VARCHAR(50) NOT NULL REFERENCES case_type(code),
    rule_name VARCHAR(100) NOT NULL,
    rule_expression VARCHAR(1000) NOT NULL,
    priority INT NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Seed the 10 case types
INSERT INTO case_type (code, name, description, active) VALUES
('COMPLIANCE', 'Compliance', 'Compliance cases', TRUE),
('AUDIT', 'Audit', 'Audit cases', TRUE),
('OBJECTION', 'Objection', 'Objection cases', TRUE),
('APPEAL', 'Appeal', 'Appeal cases', TRUE),
('INVESTIGATION', 'Investigation', 'Investigation cases', TRUE),
('LITIGATION', 'Litigation', 'Litigation cases', TRUE),
('BANKRUPTCY', 'Bankruptcy', 'Bankruptcy cases', TRUE),
('DELINQUENCY', 'Delinquency', 'Delinquency cases', TRUE),
('DEBT', 'Debt', 'Debt cases', TRUE),
('INTELLIGENCE', 'Intelligence', 'Intelligence cases', TRUE);

-- Seed common statuses for all case types
INSERT INTO case_status_definition (case_type_code, status_code, status_name, sort_order, initial_status, terminal_status)
SELECT code, 'DRAFT', 'Draft', 1, TRUE, FALSE FROM case_type;

INSERT INTO case_status_definition (case_type_code, status_code, status_name, sort_order, initial_status, terminal_status)
SELECT code, 'SUBMITTED', 'Submitted', 2, FALSE, FALSE FROM case_type;

INSERT INTO case_status_definition (case_type_code, status_code, status_name, sort_order, initial_status, terminal_status)
SELECT code, 'IN_PROGRESS', 'In Progress', 3, FALSE, FALSE FROM case_type;

INSERT INTO case_status_definition (case_type_code, status_code, status_name, sort_order, initial_status, terminal_status)
SELECT code, 'PENDING_APPROVAL', 'Pending Approval', 4, FALSE, FALSE FROM case_type;

INSERT INTO case_status_definition (case_type_code, status_code, status_name, sort_order, initial_status, terminal_status)
SELECT code, 'CLOSED', 'Closed', 5, FALSE, TRUE FROM case_type;

-- Seed default approval matrix (2 levels) for all case types
INSERT INTO approval_matrix (case_type_code, level, required_approver_role, description)
SELECT code, 1, 'SUPERVISOR', 'First level approval' FROM case_type;

INSERT INTO approval_matrix (case_type_code, level, required_approver_role, description)
SELECT code, 2, 'APPROVER', 'Second level approval' FROM case_type;