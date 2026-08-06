package com.act.casetracking.domain.aggregate;

import com.act.casetracking.domain.model.CaseAttachment;
import com.act.casetracking.domain.model.CaseStatusHistory;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Case {
    private Long id;
    private String caseNumber;
    private String caseTypeCode;
    private String title;
    private String tin;
    private String status;
    private String priority;
    private String assignedOfficerId;
    private String assigningOfficerId;
    private String createdBy;
    private Instant createdAt;
    private Instant deadline;
    private String reasons;
    private String instructions;
    private String outcome;
    private boolean isDraft;
    private Instant closedAt;
    private String closureReason;
    private Map<String, Object> dynamicFields;
    private List<CaseAttachment> attachments = new ArrayList<>();
    private List<CaseStatusHistory> statusHistory = new ArrayList<>();

    public Case() {
    }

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

    public Map<String, Object> getDynamicFields() {
        return dynamicFields;
    }

    public void setDynamicFields(Map<String, Object> dynamicFields) {
        this.dynamicFields = dynamicFields;
    }

    public List<CaseAttachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<CaseAttachment> attachments) {
        this.attachments = attachments;
    }

    public List<CaseStatusHistory> getStatusHistory() {
        return statusHistory;
    }

    public void setStatusHistory(List<CaseStatusHistory> statusHistory) {
        this.statusHistory = statusHistory;
    }

    public void addAttachment(CaseAttachment attachment) {
        this.attachments.add(attachment);
    }

    public void addStatusHistory(CaseStatusHistory history) {
        this.statusHistory.add(history);
    }
}