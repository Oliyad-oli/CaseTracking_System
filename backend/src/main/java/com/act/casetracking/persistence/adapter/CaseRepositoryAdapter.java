package com.act.casetracking.persistence.adapter;

import com.act.casetracking.application.port.CaseRepository;
import com.act.casetracking.domain.aggregate.Case;
import com.act.casetracking.domain.model.CaseAttachment;
import com.act.casetracking.domain.model.CaseStatusHistory;
import com.act.casetracking.persistence.jpa.entity.CaseAttachmentEntity;
import com.act.casetracking.persistence.jpa.entity.CaseEntity;
import com.act.casetracking.persistence.jpa.entity.CaseStatusHistoryEntity;
import com.act.casetracking.persistence.jpa.repository.CaseJpaRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CaseRepositoryAdapter implements CaseRepository {

    private final CaseJpaRepository jpaRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public CaseRepositoryAdapter(CaseJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Case save(Case caseAggregate) {
        CaseEntity entity = toEntity(caseAggregate);
        CaseEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Case> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Case> findByCaseNumber(String caseNumber) {
        return jpaRepository.findByCaseNumber(caseNumber).map(this::toDomain);
    }

    @Override
    public List<Case> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Case> findDraftsByCreatedBy(String createdBy) {
        return jpaRepository.findByCreatedByAndIsDraftTrue(createdBy).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByCaseNumber(String caseNumber) {
        return jpaRepository.existsByCaseNumber(caseNumber);
    }

    @Override
    public String generateNextCaseNumber() {
        long count = jpaRepository.countAllCases() + 1;
        String year = Year.now().format(DateTimeFormatter.ofPattern("yyyy"));
        return String.format("CTR-%s-%06d", year, count);
    }

    private CaseEntity toEntity(Case domain) {
        CaseEntity entity = new CaseEntity();
        entity.setId(domain.getId());
        entity.setCaseNumber(domain.getCaseNumber());
        entity.setCaseTypeCode(domain.getCaseTypeCode());
        entity.setTitle(domain.getTitle());
        entity.setTin(domain.getTin());
        entity.setStatus(domain.getStatus());
        entity.setPriority(domain.getPriority());
        entity.setAssignedOfficerId(domain.getAssignedOfficerId());
        entity.setAssigningOfficerId(domain.getAssigningOfficerId());
        entity.setCreatedBy(domain.getCreatedBy());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setDeadline(domain.getDeadline());
        entity.setReasons(domain.getReasons());
        entity.setInstructions(domain.getInstructions());
        entity.setOutcome(domain.getOutcome());
        entity.setDraft(domain.isDraft());
        entity.setClosedAt(domain.getClosedAt());
        entity.setClosureReason(domain.getClosureReason());

        if (domain.getDynamicFields() != null) {
            try {
                entity.setDynamicFields(objectMapper.writeValueAsString(domain.getDynamicFields()));
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to serialize dynamic fields", e);
            }
        }

        if (domain.getAttachments() != null) {
            entity.setAttachments(domain.getAttachments().stream().map(att -> {
                CaseAttachmentEntity attEntity = new CaseAttachmentEntity();
                attEntity.setCaseEntity(entity);
                attEntity.setFileName(att.getFileName());
                attEntity.setStorageRef(att.getStorageRef());
                attEntity.setUploadedBy(att.getUploadedBy());
                attEntity.setUploadedAt(att.getUploadedAt());
                attEntity.setDocType(att.getDocType());
                return attEntity;
            }).collect(Collectors.toList()));
        }

        if (domain.getStatusHistory() != null) {
            entity.setStatusHistory(domain.getStatusHistory().stream().map(sh -> {
                CaseStatusHistoryEntity shEntity = new CaseStatusHistoryEntity();
                shEntity.setCaseEntity(entity);
                shEntity.setFromStatus(sh.getFromStatus());
                shEntity.setToStatus(sh.getToStatus());
                shEntity.setChangedBy(sh.getChangedBy());
                shEntity.setChangedAt(sh.getChangedAt());
                shEntity.setReason(sh.getReason());
                return shEntity;
            }).collect(Collectors.toList()));
        }

        return entity;
    }

    private Case toDomain(CaseEntity entity) {
        Case domain = new Case();
        domain.setId(entity.getId());
        domain.setCaseNumber(entity.getCaseNumber());
        domain.setCaseTypeCode(entity.getCaseTypeCode());
        domain.setTitle(entity.getTitle());
        domain.setTin(entity.getTin());
        domain.setStatus(entity.getStatus());
        domain.setPriority(entity.getPriority());
        domain.setAssignedOfficerId(entity.getAssignedOfficerId());
        domain.setAssigningOfficerId(entity.getAssigningOfficerId());
        domain.setCreatedBy(entity.getCreatedBy());
        domain.setCreatedAt(entity.getCreatedAt());
        domain.setDeadline(entity.getDeadline());
        domain.setReasons(entity.getReasons());
        domain.setInstructions(entity.getInstructions());
        domain.setOutcome(entity.getOutcome());
        domain.setDraft(entity.isDraft());
        domain.setClosedAt(entity.getClosedAt());
        domain.setClosureReason(entity.getClosureReason());

        if (entity.getDynamicFields() != null) {
            try {
                domain.setDynamicFields(objectMapper.readValue(entity.getDynamicFields(),
                        new TypeReference<>() {}));
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to deserialize dynamic fields", e);
            }
        }

        if (entity.getAttachments() != null) {
            domain.setAttachments(entity.getAttachments().stream().map(attEntity -> {
                CaseAttachment att = new CaseAttachment();
                att.setId(attEntity.getId());
                att.setCaseId(attEntity.getCaseEntity() != null ? attEntity.getCaseEntity().getId() : null);
                att.setFileName(attEntity.getFileName());
                att.setStorageRef(attEntity.getStorageRef());
                att.setUploadedBy(attEntity.getUploadedBy());
                att.setUploadedAt(attEntity.getUploadedAt());
                att.setDocType(attEntity.getDocType());
                return att;
            }).collect(Collectors.toList()));
        }

        if (entity.getStatusHistory() != null) {
            domain.setStatusHistory(entity.getStatusHistory().stream().map(shEntity -> {
                CaseStatusHistory sh = new CaseStatusHistory();
                sh.setId(shEntity.getId());
                sh.setCaseId(shEntity.getCaseEntity() != null ? shEntity.getCaseEntity().getId() : null);
                sh.setFromStatus(shEntity.getFromStatus());
                sh.setToStatus(shEntity.getToStatus());
                sh.setChangedBy(shEntity.getChangedBy());
                sh.setChangedAt(shEntity.getChangedAt());
                sh.setReason(shEntity.getReason());
                return sh;
            }).collect(Collectors.toList()));
        }

        return domain;
    }
}