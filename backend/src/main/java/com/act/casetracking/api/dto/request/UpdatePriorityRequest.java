package com.act.casetracking.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public class UpdatePriorityRequest {
    @NotBlank(message = "priority is required")
    private String priority;
    private String reason;

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
