package com.act.casetracking.persistence.jpa.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "case_entity")
public class CaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_number", nullable = false, unique = true, length = 50)
    private String caseNumber;

    @Column(name = "case_type_code", nullable = false, length = 50)
    private String caseTypeCode;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "tin", nullable = false, length = 50)
    private String tin;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "priority", length = 20)
    private String priority;

    @Column(name = "assigned_officer_id", length = 50)
    private String assignedOfficerId;

    @Column(name = "assigning_officer_id", length = 50)
    private String assigningOfficerId;

    @Column(name = "created_by", nullable = false, length = 50)
    private String createdBy;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "deadline")
    private Instant deadline;

    @Column(name = "reasons", length = 2000)
    private String reasons;

    @Column(name = "instructions", length = 2000)
    private String instructions;

    @Column(name = "outcome", length = 2000)
    private String outcome;

    @Column(name = "is_draft", nullable = false)
    private boolean isDraft;

    @Column(name = "closed_at")
    private Instant closedAt;

    @Column(name = "closure_reason", length = 1000)
    private String closureReason;

    @Column(name = "dynamic_fields", columnDefinition = "TEXT")
    private String dynamicFields;

    @OneToMany(mappedBy = "caseEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CaseAttachmentEntity> attachments = new ArrayList<>();

    @OneToMany(mappedBy = "caseEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CaseStatusHistoryEntity> statusHistory = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getCaseTypeCode() {
        return caseTypeCode;
    }

    public void setCaseTypeCode(String caseTypeCode) {
        this.caseTypeCode = caseTypeCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) {
        this.tin = tin;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAssignedOfficerId() {
        return assignedOfficerId;
    }

    public void setAssignedOfficerId(String assignedOfficerId) {
        this.assignedOfficerId = assignedOfficerId;
    }

    public String getAssigningOfficerId() {
        return assigningOfficerId;
    }

    public void setAssigningOfficerId(String assigningOfficerId) {
        this.assigningOfficerId = assigningOfficerId;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getDeadline() {
        return deadline;
    }

    public void setDeadline(Instant deadline) {
        this.deadline = deadline;
    }

    public String getReasons() {
        return reasons;
    }

    public void setReasons(String reasons) {
        this.reasons = reasons;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public boolean isDraft() {
        return isDraft;
    }

    public void setDraft(boolean draft) {
        isDraft = draft;
    }

    public Instant getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(Instant closedAt) {
        this.closedAt = closedAt;
    }

    public String getClosureReason() {
        return closureReason;
    }

    public void setClosureReason(String closureReason) {
        this.closureReason = closureReason;
    }

    public String getDynamicFields() {
        return dynamicFields;
    }

    public void setDynamicFields(String dynamicFields) {
        this.dynamicFields = dynamicFields;
    }

    public List<CaseAttachmentEntity> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<CaseAttachmentEntity> attachments) {
        this.attachments = attachments;
    }

    public List<CaseStatusHistoryEntity> getStatusHistory() {
        return statusHistory;
    }

    public void setStatusHistory(List<CaseStatusHistoryEntity> statusHistory) {
        this.statusHistory = statusHistory;
    }
}