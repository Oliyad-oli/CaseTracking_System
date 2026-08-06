package com.act.casetracking.domain.model;

import java.util.Map;

public class WorkloadView {
    private String officerId;
    private int openCaseCount;
    private int overdueCount;
    private Map<String, Integer> casesByType;

    public WorkloadView() {}

    public WorkloadView(String officerId, int openCaseCount, int overdueCount, Map<String, Integer> casesByType) {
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
