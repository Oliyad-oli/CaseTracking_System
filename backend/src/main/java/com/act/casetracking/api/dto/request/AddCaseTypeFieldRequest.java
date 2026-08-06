package com.act.casetracking.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request body for adding a field to a case type")
public class AddCaseTypeFieldRequest {

    @Schema(description = "Field key", example = "taxPeriod")
    @NotBlank(message = "Field key is required")
    @Size(max = 100, message = "Field key must be at most 100 characters")
    private String fieldKey;

    @Schema(description = "Field label", example = "Tax Period")
    @NotBlank(message = "Label is required")
    @Size(max = 200, message = "Label must be at most 200 characters")
    private String label;

    @Schema(description = "Data type", example = "STRING")
    @NotBlank(message = "Data type is required")
    @Size(max = 50, message = "Data type must be at most 50 characters")
    private String dataType;

    @Schema(description = "Whether the field is required", example = "true")
    private boolean required;

    @Schema(description = "Validation regex", example = "^[0-9]{4}$")
    @Size(max = 500, message = "Validation regex must be at most 500 characters")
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