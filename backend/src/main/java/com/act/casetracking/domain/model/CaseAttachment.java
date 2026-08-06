package com.act.casetracking.domain.model;

import java.time.Instant;

public class CaseAttachment {
    private Long id;
    private Long caseId;
    private String fileName;
    private String storageRef;
    private String uploadedBy;
    private Instant uploadedAt;
    private String docType;

    public CaseAttachment() {
    }

    public CaseAttachment(Long caseId, String fileName, String storageRef, String uploadedBy, String docType) {
        this.caseId = caseId;
        this.fileName = fileName;
        this.storageRef = storageRef;
        this.uploadedBy = uploadedBy;
        this.uploadedAt = Instant.now();
        this.docType = docType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCaseId() {
        return caseId;
    }

    public void setCaseId(Long caseId) {
        this.caseId = caseId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStorageRef() {
        return storageRef;
    }

    public void setStorageRef(String storageRef) {
        this.storageRef = storageRef;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public Instant getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(Instant uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public String getDocType() {
        return docType;
    }

    public void setDocType(String docType) {
        this.docType = docType;
    }
}