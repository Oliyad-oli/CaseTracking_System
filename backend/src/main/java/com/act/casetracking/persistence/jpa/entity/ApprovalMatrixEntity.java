package com.act.casetracking.persistence.jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "approval_matrix")
public class ApprovalMatrixEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_type_code", nullable = false, length = 50)
    private String caseTypeCode;

    @Column(name = "level", nullable = false)
    private int level;

    @Column(name = "required_approver_role", nullable = false, length = 50)
    private String requiredApproverRole;

    @Column(name = "description", length = 500)
    private String description;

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