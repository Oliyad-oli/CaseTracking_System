package com.act.casetracking.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Case search/filter criteria")
public class CaseSearchRequest {
    @Schema(description = "Filter by case status")
    private String status;
    
    @Schema(description = "Filter by TIN (taxpayer identification number)")
    private String tin;
    
    @Schema(description = "Filter by case type code")
    private String caseType;
    
    @Schema(description = "Filter by assigned officer ID")
    private String assignedOfficer;
    
    @Schema(description = "Filter by date range start (ISO-8601)")
    private LocalDateTime fromDate;
    
    @Schema(description = "Filter by date range end (ISO-8601)")
    private LocalDateTime toDate;
    
    @Schema(description = "Page number (0-based)", example = "0")
    private Integer page = 0;
    
    @Schema(description = "Page size", example = "20")
    private Integer size = 20;
    
    @Schema(description = "Sort field and direction (e.g., createdAt,desc)", example = "createdAt,desc")
    private String sort = "createdAt,desc";

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }
    public String getCaseType() { return caseType; }
    public void setCaseType(String caseType) { this.caseType = caseType; }
    public String getAssignedOfficer() { return assignedOfficer; }
    public void setAssignedOfficer(String assignedOfficer) { this.assignedOfficer = assignedOfficer; }
    public LocalDateTime getFromDate() { return fromDate; }
    public void setFromDate(LocalDateTime fromDate) { this.fromDate = fromDate; }
    public LocalDateTime getToDate() { return toDate; }
    public void setToDate(LocalDateTime toDate) { this.toDate = toDate; }
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }
    public String getSort() { return sort; }
    public void setSort(String sort) { this.sort = sort; }
}
