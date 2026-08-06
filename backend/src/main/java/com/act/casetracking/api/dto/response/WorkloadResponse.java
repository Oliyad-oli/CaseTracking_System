package com.act.casetracking.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Map;

@Schema(description = "Workload view for an officer")
public class WorkloadResponse {
    @Schema(description = "Officer ID")
    private String officerId;
    @Schema(description = "Number of open cases")
    private int openCaseCount;
    @Schema(description = "Number of overdue cases")
    private int overdueCount;
    @Schema(description = "Cases grouped by type")
    private Map<String, Integer> casesByType;

    public WorkloadResponse() {}
    public WorkloadResponse(String officerId, int openCaseCount, int overdueCount, Map<String, Integer> casesByType) {
        this.officerId = officerId;
        this.openCaseCount = openCaseCount;
        this.overdueCount = overdueCount;
        this.casesByType = casesByType;
    }
    public String getOfficerId() { return officerId; }
    public void setOfficerId(String officerId) { this.officerId = officerId; }
    public int getOpenCaseCount() { return openCaseCount; }
    public void setOpenCaseCount(int openCaseCount) { this.openCaseCount = openCaseCount; }
    public int getOverdueCount() { return overdueCount; }
    public void setOverdueCount(int overdueCount) { this.overdueCount = overdueCount; }
    public Map<String, Integer> getCasesByType() { return casesByType; }
    public void setCasesByType(Map<String, Integer> casesByType) { this.casesByType = casesByType; }
}
