package com.act.casetracking.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for adding a status to a case type")
public class AddCaseTypeStatusRequest {

    @Schema(description = "Status code", example = "OPEN")
    @NotBlank(message = "Status code is required")
    @Size(max = 50, message = "Status code must be at most 50 characters")
    private String statusCode;

    @Schema(description = "Status name", example = "Open")
    @NotBlank(message = "Status name is required")
    @Size(max = 100, message = "Status name must be at most 100 characters")
    private String statusName;

    @Schema(description = "Sort order", example = "1")
    private int sortOrder;

    @Schema(description = "Whether this is the initial status", example = "true")
    private boolean initialStatus;

    @Schema(description = "Whether this is a terminal status", example = "false")
    private boolean terminalStatus;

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