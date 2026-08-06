package com.act.casetracking.domain.model;

public class ApprovalMatrix {
    private Long id;
    private String caseTypeCode;
    private int level;
    private String requiredApproverRole;
    private String description;

    public ApprovalMatrix() {
    }

    public ApprovalMatrix(String caseTypeCode, int level, String requiredApproverRole, String description) {
        this.caseTypeCode = caseTypeCode;
        this.level = level;
        this.requiredApproverRole = requiredApproverRole;
        this.description = description;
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