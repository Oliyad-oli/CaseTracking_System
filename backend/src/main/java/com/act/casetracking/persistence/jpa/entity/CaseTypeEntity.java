package com.act.casetracking.persistence.jpa.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "case_type")
public class CaseTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "caseTypeCode", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CaseTypeFieldEntity> fields = new ArrayList<>();

    @OneToMany(mappedBy = "caseTypeCode", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CaseStatusDefinitionEntity> statuses = new ArrayList<>();

    @OneToMany(mappedBy = "caseTypeCode", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApprovalMatrixEntity> approvalMatrix = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<CaseTypeFieldEntity> getFields() {
        return fields;
    }

    public void setFields(List<CaseTypeFieldEntity> fields) {
        this.fields = fields;
    }

    public List<CaseStatusDefinitionEntity> getStatuses() {
        return statuses;
    }

    public void setStatuses(List<CaseStatusDefinitionEntity> statuses) {
        this.statuses = statuses;
    }

    public List<ApprovalMatrixEntity> getApprovalMatrix() {
        return approvalMatrix;
    }

    public void setApprovalMatrix(List<ApprovalMatrixEntity> approvalMatrix) {
        this.approvalMatrix = approvalMatrix;
    }
}