package com.act.casetracking.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Schema(description = "Case response")
public class CaseResponse {

    @Schema(description = "Internal case ID")
    private Long id;

    @Schema(description = "Human-readable case number", example = "CTR-2026-000001")
    private String caseNumber;

    @Schema(description = "Case type code", example = "COMPLIANCE")
    private String caseTypeCode;

    @Schema(description = "Case title", example = "Tax compliance review for ABC Corp")
    private String title;

    @Schema(description = "Taxpayer TIN", example = "1234567890")
    private String tin;

    @Schema(description = "Case status", example = "DRAFT")
    private String status;

    @Schema(description = "Case priority", example = "HIGH")
    private String priority;

    @Schema(description = "Assigned officer ID")
    private String assignedOfficerId;

    @Schema(description = "Assigning officer ID")
    private String assigningOfficerId;

    @Schema(description = "Created by officer ID")
    private String createdBy;

    @Schema(description = "Created at timestamp")
    private Instant createdAt;

    @Schema(description = "Deadline")
    private Instant deadline;

    @Schema(description = "Reasons for the case")
    private String reasons;

    @Schema(description = "Instructions for the case")
    private String instructions;

    @Schema(description = "Case outcome")
    private String outcome;

    @Schema(description = "Whether this is a draft")
    private boolean isDraft;

    @Schema(description = "Closed at timestamp")
    private Instant closedAt;

    @Schema(description = "Closure reason")
    private String closureReason;

    @Schema(description = "Dynamic fields specific to the case type")
    private Map<String, Object> dynamicFields;

    @Schema(description = "Case attachments")
    private List<CaseAttachmentResponse> attachments;

    @Schema(description = "Status history")
    private List<CaseStatusHistoryResponse> statusHistory;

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

    public List<CaseAttachmentResponse> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<CaseAttachmentResponse> attachments) {
        this.attachments = attachments;
    }

    public List<CaseStatusHistoryResponse> getStatusHistory() {
        return statusHistory;
    }

    public void setStatusHistory(List<CaseStatusHistoryResponse> statusHistory) {
        this.statusHistory = statusHistory;
    }

    @Schema(description = "Case attachment response")
    public static class CaseAttachmentResponse {
        private Long id;
        private String fileName;
        private String storageRef;
        private String uploadedBy;
        private Instant uploadedAt;
        private String docType;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public String getStorageRef() {
            return storageRef;
        }

        public void setStorageRef(String storageRef) {
            this.storageRef = storageRef;
        }

        public String getUploadedBy() {
            return uploadedBy;
        }

        public void setUploadedBy(String uploadedBy) {
            this.uploadedBy = uploadedBy;
        }

        public Instant getUploadedAt() {
            return uploadedAt;
        }

        public void setUploadedAt(Instant uploadedAt) {
            this.uploadedAt = uploadedAt;
        }

        public String getDocType() {
            return docType;
        }

        public void setDocType(String docType) {
            this.docType = docType;
        }
    }

    @Schema(description = "Case status history response")
    public static class CaseStatusHistoryResponse {
        private String fromStatus;
        private String toStatus;
        private String changedBy;
        private Instant changedAt;
        private String reason;

        public String getFromStatus() {
            return fromStatus;
        }

        public void setFromStatus(String fromStatus) {
            this.fromStatus = fromStatus;
        }

        public String getToStatus() {
            return toStatus;
        }

        public void setToStatus(String toStatus) {
            this.toStatus = toStatus;
        }

        public String getChangedBy() {
            return changedBy;
        }

        public void setChangedBy(String changedBy) {
            this.changedBy = changedBy;
        }

        public Instant getChangedAt() {
            return changedAt;
        }

        public void setChangedAt(Instant changedAt) {
            this.changedAt = changedAt;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }
}