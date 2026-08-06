package com.act.casetracking.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public class DeassignCaseRequest {
    @NotBlank(message = "reason is required")
    private String reason;

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
