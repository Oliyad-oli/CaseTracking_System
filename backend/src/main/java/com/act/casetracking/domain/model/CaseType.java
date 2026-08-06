package com.act.casetracking.domain.model;

import java.util.ArrayList;
import java.util.List;

public class CaseType {
    private String code;
    private String name;
    private String description;
    private boolean active;
    private List<CaseTypeField> fields = new ArrayList<>();
    private List<CaseStatusDefinition> statuses = new ArrayList<>();
    private List<ApprovalMatrix> approvalMatrix = new ArrayList<>();

    public CaseType() {
    }

    public CaseType(String code, String name, String description, boolean active) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.active = active;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<CaseTypeField> getFields() {
        return fields;
    }

    public void setFields(List<CaseTypeField> fields) {
        this.fields = fields;
    }

    public List<CaseStatusDefinition> getStatuses() {
        return statuses;
    }

    public void setStatuses(List<CaseStatusDefinition> statuses) {
        this.statuses = statuses;
    }

    public List<ApprovalMatrix> getApprovalMatrix() {
        return approvalMatrix;
    }

    public void setApprovalMatrix(List<ApprovalMatrix> approvalMatrix) {
        this.approvalMatrix = approvalMatrix;
    }

    public void addField(CaseTypeField field) {
        this.fields.add(field);
    }

    public void addStatus(CaseStatusDefinition status) {
        this.statuses.add(status);
    }

    public void addApprovalLevel(ApprovalMatrix level) {
        this.approvalMatrix.add(level);
    }
}