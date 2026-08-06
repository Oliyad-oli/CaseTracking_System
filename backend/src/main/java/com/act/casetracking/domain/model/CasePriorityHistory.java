package com.act.casetracking.domain.model;

import java.time.Instant;

public class CasePriorityHistory {
    private Long id;
    private Long caseId;
    private String oldPriority;
    private String newPriority;
    private String changedBy;
    private String reason;
    private Instant changedAt;

    public CasePriorityHistory() {}

    public CasePriorityHistory(Long caseId, String oldPriority, String newPriority, String changedBy, String reason) {
        this.caseId = caseId;
        this.oldPriority = oldPriority;
        this.newPriority = newPriority;
        this.changedBy = changedBy;
        this.reason = reason;
        this.changedAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCaseId() { return caseId; }
    public void setCaseId(Long caseId) { this.caseId = caseId; }
    public String getOldPriority() { return oldPriority; }
    public void setOldPriority(String oldPriority) { this.oldPriority = oldPriority; }
    public String getNewPriority() { return newPriority; }
    public void setNewPriority(String newPriority) { this.newPriority = newPriority; }
    public String getChangedBy() { return changedBy; }
    public void setChangedBy(String changedBy) { this.changedBy = changedBy; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public Instant getChangedAt() { return changedAt; }
    public void setChangedAt(Instant changedAt) { this.changedAt = changedAt; }
}
