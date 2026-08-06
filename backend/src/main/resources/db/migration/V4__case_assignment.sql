-- Case Assignment History table
CREATE TABLE IF NOT EXISTS case_assignment_history (
    id BIGSERIAL PRIMARY KEY,
    case_id BIGINT NOT NULL,
    assigned_officer_id VARCHAR(255),
    assigning_officer_id VARCHAR(255) NOT NULL,
    reason TEXT,
    action VARCHAR(50) NOT NULL,
    assigned_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_assignment_history_case FOREIGN KEY (case_id) REFERENCES cases(id) ON DELETE CASCADE
);

CREATE INDEX idx_assignment_history_case_id ON case_assignment_history(case_id);
CREATE INDEX idx_assignment_history_assigned_officer ON case_assignment_history(assigned_officer_id);
CREATE INDEX idx_assignment_history_assigned_at ON case_assignment_history(assigned_at);

-- Case Priority History table
CREATE TABLE IF NOT EXISTS case_priority_history (
    id BIGSERIAL PRIMARY KEY,
    case_id BIGINT NOT NULL,
    old_priority VARCHAR(50) NOT NULL,
    new_priority VARCHAR(50) NOT NULL,
    changed_by VARCHAR(255) NOT NULL,
    reason TEXT,
    changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_priority_history_case FOREIGN KEY (case_id) REFERENCES cases(id) ON DELETE CASCADE
);

CREATE INDEX idx_priority_history_case_id ON case_priority_history(case_id);
CREATE INDEX idx_priority_history_changed_at ON case_priority_history(changed_at);
