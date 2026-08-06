package com.act.casetracking.persistence.jpa.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "case_assignment_history")
public class CaseAssignmentHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_id", nullable = false)
    private Long caseId;

    @Column(name = "assigned_officer_id")
    private String assignedOfficerId;

    @Column(name = "assigning_officer_id", nullable = false)
    private String assigningOfficerId;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(nullable = false)
    private String action;

    @Column(name = "assigned_at", nullable = false)
    private Instant assignedAt;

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
