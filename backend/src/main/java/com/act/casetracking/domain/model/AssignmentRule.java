package com.act.casetracking.domain.model;

public class AssignmentRule {
    private Long id;
    private String caseTypeCode;
    private String ruleName;
    private String ruleExpression;
    private int priority;
    private boolean active;

    public AssignmentRule() {
    }

    public AssignmentRule(String caseTypeCode, String ruleName, String ruleExpression,
                          int priority, boolean active) {
        this.caseTypeCode = caseTypeCode;
        this.ruleName = ruleName;
        this.ruleExpression = ruleExpression;
        this.priority = priority;
        this.active = active;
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

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getRuleExpression() {
        return ruleExpression;
    }

    public void setRuleExpression(String ruleExpression) {
        this.ruleExpression = ruleExpression;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}