package com.act.casetracking.persistence.jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "case_status_definition")
public class CaseStatusDefinitionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_type_code", nullable = false, length = 50)
    private String caseTypeCode;

    @Column(name = "status_code", nullable = false, length = 50)
    private String statusCode;

    @Column(name = "status_name", nullable = false, length = 100)
    private String statusName;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(name = "initial_status", nullable = false)
    private boolean initialStatus;

    @Column(name = "terminal_status", nullable = false)
    private boolean terminalStatus;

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