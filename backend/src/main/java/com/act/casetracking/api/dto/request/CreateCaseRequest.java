package com.act.casetracking.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.Map;

@Schema(description = "Request body for creating a case")
public class CreateCaseRequest {

    @Schema(description = "Case type code", example = "COMPLIANCE")
    @NotBlank(message = "Case type code is required")
    @Size(max = 50, message = "Case type code must be at most 50 characters")
    private String caseTypeCode;

    @Schema(description = "Case title", example = "Tax compliance review for ABC Corp")
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    private String title;

    @Schema(description = "Taxpayer TIN", example = "1234567890")
    @NotBlank(message = "TIN is required")
    @Size(max = 50, message = "TIN must be at most 50 characters")
    private String tin;

    @Schema(description = "Case priority", example = "HIGH")
    private String priority;

    @Schema(description = "Deadline", example = "2026-12-31T00:00:00Z")
    private Instant deadline;

    @Schema(description = "Reasons for the case", example = "Suspected underreporting")
    @Size(max = 2000, message = "Reasons must be at most 2000 characters")
    private String reasons;

    @Schema(description = "Instructions for the case", example = "Review all financial records")
    @Size(max = 2000, message = "Instructions must be at most 2000 characters")
    private String instructions;

    @Schema(description = "Whether this is a draft", example = "false")
    private boolean isDraft;

    @Schema(description = "Dynamic fields specific to the case type")
    private Map<String, Object> dynamicFields;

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

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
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

    public boolean isDraft() {
        return isDraft;
    }

    public void setDraft(boolean draft) {
        isDraft = draft;
    }

    public Map<String, Object> getDynamicFields() {
        return dynamicFields;
    }

    public void setDynamicFields(Map<String, Object> dynamicFields) {
        this.dynamicFields = dynamicFields;
    }
}