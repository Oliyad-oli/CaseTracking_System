package com.act.casetracking.domain.model;

public class CaseStatusDefinition {
    private Long id;
    private String caseTypeCode;
    private String statusCode;
    private String statusName;
    private int sortOrder;
    private boolean initialStatus;
    private boolean terminalStatus;

    public CaseStatusDefinition() {
    }

    public CaseStatusDefinition(String caseTypeCode, String statusCode, String statusName,
                                int sortOrder, boolean initialStatus, boolean terminalStatus) {
        this.caseTypeCode = caseTypeCode;
        this.statusCode = statusCode;
        this.statusName = statusName;
        this.sortOrder = sortOrder;
        this.initialStatus = initialStatus;
        this.terminalStatus = terminalStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCaseTypeCode() {
        return caseTypeCode;
    }

    public void setCaseTypeCode(String caseTypeCode) {
        this.caseTypeCode = caseTypeCode;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public boolean isInitialStatus() {
        return initialStatus;
    }

    public void setInitialStatus(boolean initialStatus) {
        this.initialStatus = initialStatus;
    }

    public boolean isTerminalStatus() {
        return terminalStatus;
    }

    public void setTerminalStatus(boolean terminalStatus) {
        this.terminalStatus = terminalStatus;
    }
}