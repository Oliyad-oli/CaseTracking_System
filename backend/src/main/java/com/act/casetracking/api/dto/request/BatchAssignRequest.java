package com.act.casetracking.api.dto.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class BatchAssignRequest {
    @NotEmpty(message = "caseNumbers is required")
    private List<String> caseNumbers;
    private String officerOrTeamId;
    private String reason;

    public List<String> getCaseNumbers() { return caseNumbers; }
    public void setCaseNumbers(List<String> caseNumbers) { this.caseNumbers = caseNumbers; }
    public String getOfficerOrTeamId() { return officerOrTeamId; }
    public void setOfficerOrTeamId(String officerOrTeamId) { this.officerOrTeamId = officerOrTeamId; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
