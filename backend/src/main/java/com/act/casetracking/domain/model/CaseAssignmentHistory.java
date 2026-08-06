package com.act.casetracking.domain.model;

import java.time.Instant;

public class CaseAssignmentHistory {
    private Long id;
    private Long caseId;
    private String assignedOfficerId;
    private String assigningOfficerId;
    private String reason;
    private String action;
    private Instant assignedAt;

    public CaseAssignmentHistory() {}

    public CaseAssignmentHistory(Long caseId, String assignedOfficerId, String assigningOfficerId, String reason, String action) {
        this.caseId = caseId;
        this.assignedOfficerId = assignedOfficerId;
        this.assigningOfficerId = assigningOfficerId;
        this.reason = reason;
        this.action = action;
        this.assignedAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    public String getAssignedOfficerId() { return assignedOfficerId; }
    public void setAssignedOfficerId(String assignedOfficerId) { this.assignedOfficerId = assignedOfficerId; }
    public String getAssigningOfficerId() { return assigningOfficerId; }
    public void setAssigningOfficerId(String assigningOfficerId) { this.assigningOfficerId = assigningOfficerId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public Instant getAssignedAt() { return assignedAt; }
    public void setAssignedAt(Instant assignedAt) { this.assignedAt = assignedAt; }
}
