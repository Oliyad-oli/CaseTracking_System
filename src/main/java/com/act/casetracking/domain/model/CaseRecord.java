package com.act.casetracking.domain.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "case_record")
public class CaseRecord {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "case_number", nullable = false, unique = true)
    private String caseNumber;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "category", nullable = false)
    @Enumerated(EnumType.STRING)
    private CaseCategory category;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private CaseStatus status;

    @Column(name = "priority", nullable = false)
    @Enumerated(EnumType.STRING)
    private PriorityLevel priority;

    @Column(name = "risk_level", nullable = false)
    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;

    @Column(name = "tin")
    private String tin;

    @Column(name = "taxpayer_name", nullable = false)
    private String taxpayerName;

    @Column(name = "entity_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private EntityType entityType;

    @Column(name = "reasons")
    private String reasons;

    @Column(name = "instructions")
    private String instructions;

    @Column(name = "estimated_amount_etb", precision = 18, scale = 2)
    private Double estimatedAmountEtb;

    @Column(name = "assessed_amount_etb", precision = 18, scale = 2)
    private Double assessedAmountEtb;

    @Column(name = "collected_amount_etb", precision = 18, scale = 2)
    private Double collectedAmountEtb;

    @Column(name = "written_off_etb", precision = 18, scale = 2)
    private Double writtenOffEtb;

    @Column(name = "refund_amount_etb", precision = 18, scale = 2)
    private Double refundAmountEtb;

    @Column(name = "deadline")
    private java.time.LocalDate deadline;

    @Column(name = "target_days")
    private Integer targetDays;

    @Column(name = "created_by")
    private UUID createdBy;

    @Column(name = "assigning_officer_id")
    private UUID assigningOfficerId;

    @Column(name = "assigned_officer_id")
    private UUID assignedOfficerId;

    @Column(name = "assigned_unit_id")
    private UUID assignedUnitId;

    @Column(name = "assigned_date")
    private Instant assignedDate;

    @Column(name = "assignment_reason")
    private String assignmentReason;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "last_activity_at", nullable = false)
    private Instant lastActivityAt;

    @Column(name = "closed_flag", nullable = false)
    private Boolean closedFlag;

    @Column(name = "type_specific_data", columnDefinition = "jsonb")
    private String typeSpecificData;

    // Default constructor
    public CaseRecord() {
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.lastActivityAt = Instant.now();
        this.closedFlag = false;
    }

    // Getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getCaseNumber() { return caseNumber; }
    public void setCaseNumber(String caseNumber) { this.caseNumber = caseNumber; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public CaseCategory getCategory() { return category; }
    public void setCategory(CaseCategory category) { this.category = category; }

    public CaseStatus getStatus() { return status; }
    public void setStatus(CaseStatus status) { this.status = status; }

    public PriorityLevel getPriority() { return priority; }
    public void setPriority(PriorityLevel priority) { this.priority = priority; }

    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; }

    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }

    public String getTaxpayerName() { return taxpayerName; }
    public void setTaxpayerName(String taxpayerName) { this.taxpayerName = taxpayerName; }

    public EntityType getEntityType() { return entityType; }
    public void setEntityType(EntityType entityType) { this.entityType = entityType; }

    public String getReasons() { return reasons; }
    public void setReasons(String reasons) { this.reasons = reasons; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public Double getEstimatedAmountEtb() { return estimatedAmountEtb; }
    public void setEstimatedAmountEtb(Double estimatedAmountEtb) { this.estimatedAmountEtb = estimatedAmountEtb; }

    public Double getAssessedAmountEtb() { return assessedAmountEtb; }
    public void setAssessedAmountEtb(Double assessedAmountEtb) { this.assessedAmountEtb = assessedAmountEtb; }

    public Double getCollectedAmountEtb() { return collectedAmountEtb; }
    public void setCollectedAmountEtb(Double collectedAmountEtb) { this.collectedAmountEtb = collectedAmountEtb; }

    public Double getWrittenOffEtb() { return writtenOffEtb; }
    public void setWrittenOffEtb(Double writtenOffEtb) { this.writtenOffEtb = writtenOffEtb; }

    public Double getRefundAmountEtb() { return refundAmountEtb; }
    public void setRefundAmountEtb(Double refundAmountEtb) { this.refundAmountEtb = refundAmountEtb; }

    public java.time.LocalDate getDeadline() { return deadline; }
    public void setDeadline(java.time.LocalDate deadline) { this.deadline = deadline; }

    public Integer getTargetDays() { return targetDays; }
    public void setTargetDays(Integer targetDays) { this.targetDays = targetDays; }

    public UUID getCreatedBy() { return createdBy; }
    public void setCreatedBy(UUID createdBy) { this.createdBy = createdBy; }

    public UUID getAssigningOfficerId() { return assigningOfficerId; }
    public void setAssigningOfficerId(UUID assigningOfficerId) { this.assigningOfficerId = assigningOfficerId; }

    public UUID getAssignedOfficerId() { return assignedOfficerId; }
    public void setAssignedOfficerId(UUID assignedOfficerId) { this.assignedOfficerId = assignedOfficerId; }

    public UUID getAssignedUnitId() { return assignedUnitId; }
    public void setAssignedUnitId(UUID assignedUnitId) { this.assignedUnitId = assignedUnitId; }

    public Instant getAssignedDate() { return assignedDate; }
    public void setAssignedDate(Instant assignedDate) { this.assignedDate = assignedDate; }

    public String getAssignmentReason() { return assignmentReason; }
    public void setAssignmentReason(String assignmentReason) { this.assignmentReason = assignmentReason; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getLastActivityAt() { return lastActivityAt; }
    public void setLastActivityAt(Instant lastActivityAt) { this.lastActivityAt = lastActivityAt; }

    public Boolean getClosedFlag() { return closedFlag; }
    public void setClosedFlag(Boolean closedFlag) { this.closedFlag = closedFlag; }

    public String getTypeSpecificData() { return typeSpecificData; }
    public void setTypeSpecificData(String typeSpecificData) { this.typeSpecificData = typeSpecificData; }
}