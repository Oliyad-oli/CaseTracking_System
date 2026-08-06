package com.act.casetracking.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for adding an approval level to a case type")
public class AddApprovalMatrixRequest {

    @Schema(description = "Approval level", example = "1")
    @Min(value = 1, message = "Level must be at least 1")
    private int level;

    @Schema(description = "Required approver role", example = "SUPERVISOR")
    @NotBlank(message = "Required approver role is required")
    @Size(max = 50, message = "Required approver role must be at most 50 characters")
    private String requiredApproverRole;

    @Schema(description = "Approval level description", example = "First level approval")
    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getRequiredApproverRole() {
        return requiredApproverRole;
    }

    public void setRequiredApproverRole(String requiredApproverRole) {
        this.requiredApproverRole = requiredApproverRole;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}