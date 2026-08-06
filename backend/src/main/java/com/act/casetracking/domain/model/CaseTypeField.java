package com.act.casetracking.domain.model;

public class CaseTypeField {
    private Long id;
    private String caseTypeCode;
    private String fieldKey;
    private String label;
    private String dataType;
    private boolean required;
    private String validationRegex;
    private int sortOrder;

    public CaseTypeField() {
    }

    public CaseTypeField(String caseTypeCode, String fieldKey, String label, String dataType,
                         boolean required, String validationRegex, int sortOrder) {
        this.caseTypeCode = caseTypeCode;
        this.fieldKey = fieldKey;
        this.label = label;
        this.dataType = dataType;
        this.required = required;
        this.validationRegex = validationRegex;
        this.sortOrder = sortOrder;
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