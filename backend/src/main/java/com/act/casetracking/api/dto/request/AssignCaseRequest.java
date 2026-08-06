package com.act.casetracking.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public class AssignCaseRequest {
    @NotBlank(message = "officerOrTeamId is required")
    private String officerOrTeamId;
    private String reason;

    public String getOfficerOrTeamId() { return officerOrTeamId; }
    public void setOfficerOrTeamId(String officerOrTeamId) { this.officerOrTeamId = officerOrTeamId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
