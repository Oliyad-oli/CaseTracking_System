package com.act.casetracking.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Case type response")
public class CaseTypeResponse {

    @Schema(description = "Case type code", example = "COMPLIANCE")
    private String code;

    @Schema(description = "Case type name", example = "Compliance")
    private String name;

    @Schema(description = "Case type description", example = "Compliance cases")
    private String description;

    @Schema(description = "Whether the case type is active", example = "true")
    private boolean active;

    @Schema(description = "List of custom fields")
    private List<CaseTypeFieldResponse> fields;

    @Schema(description = "List of allowed statuses")
    private List<CaseStatusResponse> statuses;

    @Schema(description = "List of approval levels")
    private List<ApprovalMatrixResponse> approvalMatrix;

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

    public List<CaseTypeFieldResponse> getFields() {
        return fields;
    }

    public void setFields(List<CaseTypeFieldResponse> fields) {
        this.fields = fields;
    }

    public List<CaseStatusResponse> getStatuses() {
        return statuses;
    }

    public void setStatuses(List<CaseStatusResponse> statuses) {
        this.statuses = statuses;
    }

    public List<ApprovalMatrixResponse> getApprovalMatrix() {
        return approvalMatrix;
    }

    public void setApprovalMatrix(List<ApprovalMatrixResponse> approvalMatrix) {
        this.approvalMatrix = approvalMatrix;
    }

    @Schema(description = "Case type field response")
    public static class CaseTypeFieldResponse {
        @Schema(description = "Field key", example = "taxPeriod")
        private String fieldKey;

        @Schema(description = "Field label", example = "Tax Period")
        private String label;

        @Schema(description = "Data type", example = "STRING")
        private String dataType;

        @Schema(description = "Whether the field is required", example = "true")
        private boolean required;

        @Schema(description = "Validation regex", example = "^[0-9]{4}$")
        private String validationRegex;

        @Schema(description = "Sort order", example = "1")
        private int sortOrder;

        public String getFieldKey() {
            return fieldKey;
        }

        public void setFieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
        }

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public String getDataType() {
            return dataType;
        }

        public void setDataType(String dataType) {
            this.dataType = dataType;
        }

        public boolean isRequired() {
            return required;
        }

        public void setRequired(boolean required) {
            this.required = required;
        }

        public String getValidationRegex() {
            return validationRegex;
        }

        public void setValidationRegex(String validationRegex) {
            this.validationRegex = validationRegex;
        }

        public int getSortOrder() {
            return sortOrder;
        }

        public void setSortOrder(int sortOrder) {
            this.sortOrder = sortOrder;
        }
    }

    @Schema(description = "Case status response")
    public static class CaseStatusResponse {
        @Schema(description = "Status code", example = "OPEN")
        private String statusCode;

        @Schema(description = "Status name", example = "Open")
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

    @Schema(description = "Approval matrix response")
    public static class ApprovalMatrixResponse {
        @Schema(description = "Approval level", example = "1")
        private int level;

        @Schema(description = "Required approver role", example = "SUPERVISOR")
        private String requiredApproverRole;

        @Schema(description = "Approval level description", example = "First level approval")
        private String description;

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
}