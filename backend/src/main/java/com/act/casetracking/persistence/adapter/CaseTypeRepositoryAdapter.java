package com.act.casetracking.persistence.adapter;

import com.act.casetracking.application.port.CaseTypeRepository;
import com.act.casetracking.domain.model.ApprovalMatrix;
import com.act.casetracking.domain.model.CaseStatusDefinition;
import com.act.casetracking.domain.model.CaseType;
import com.act.casetracking.domain.model.CaseTypeField;
import com.act.casetracking.persistence.jpa.entity.ApprovalMatrixEntity;
import com.act.casetracking.persistence.jpa.entity.CaseStatusDefinitionEntity;
import com.act.casetracking.persistence.jpa.entity.CaseTypeEntity;
import com.act.casetracking.persistence.jpa.entity.CaseTypeFieldEntity;
import com.act.casetracking.persistence.jpa.repository.CaseTypeJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CaseTypeRepositoryAdapter implements CaseTypeRepository {

    private final CaseTypeJpaRepository jpaRepository;

    public CaseTypeRepositoryAdapter(CaseTypeJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public CaseType save(CaseType caseType) {
        CaseTypeEntity entity = toEntity(caseType);
        CaseTypeEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<CaseType> findByCode(String code) {
        return jpaRepository.findByCode(code).map(this::toDomain);
    }

    @Override
    public List<CaseType> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaRepository.existsByCode(code);
    }

    @Override
    public void deleteByCode(String code) {
        jpaRepository.deleteByCode(code);
    }

    private CaseTypeEntity toEntity(CaseType domain) {
        CaseTypeEntity entity = new CaseTypeEntity();
        entity.setCode(domain.getCode());
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setActive(domain.isActive());

        if (domain.getFields() != null) {
            entity.setFields(domain.getFields().stream().map(field -> {
                CaseTypeFieldEntity fieldEntity = new CaseTypeFieldEntity();
                fieldEntity.setCaseTypeCode(domain.getCode());
                fieldEntity.setFieldKey(field.getFieldKey());
                fieldEntity.setLabel(field.getLabel());
                fieldEntity.setDataType(field.getDataType());
                fieldEntity.setRequired(field.isRequired());
                fieldEntity.setValidationRegex(field.getValidationRegex());
                fieldEntity.setSortOrder(field.getSortOrder());
                return fieldEntity;
            }).collect(Collectors.toList()));
        }

        if (domain.getStatuses() != null) {
            entity.setStatuses(domain.getStatuses().stream().map(status -> {
                CaseStatusDefinitionEntity statusEntity = new CaseStatusDefinitionEntity();
                statusEntity.setCaseTypeCode(domain.getCode());
                statusEntity.setStatusCode(status.getStatusCode());
                statusEntity.setStatusName(status.getStatusName());
                statusEntity.setSortOrder(status.getSortOrder());
                statusEntity.setInitialStatus(status.isInitialStatus());
                statusEntity.setTerminalStatus(status.isTerminalStatus());
                return statusEntity;
            }).collect(Collectors.toList()));
        }

        if (domain.getApprovalMatrix() != null) {
            entity.setApprovalMatrix(domain.getApprovalMatrix().stream().map(level -> {
                ApprovalMatrixEntity levelEntity = new ApprovalMatrixEntity();
                levelEntity.setCaseTypeCode(domain.getCode());
                levelEntity.setLevel(level.getLevel());
                levelEntity.setRequiredApproverRole(level.getRequiredApproverRole());
                levelEntity.setDescription(level.getDescription());
                return levelEntity;
            }).collect(Collectors.toList()));
        }

        return entity;
    }

    private CaseType toDomain(CaseTypeEntity entity) {
        CaseType domain = new CaseType();
        domain.setCode(entity.getCode());
        domain.setName(entity.getName());
        domain.setDescription(entity.getDescription());
        domain.setActive(entity.isActive());

        if (entity.getFields() != null) {
            domain.setFields(entity.getFields().stream().map(fieldEntity -> {
                CaseTypeField field = new CaseTypeField();
                field.setId(fieldEntity.getId());
                field.setCaseTypeCode(fieldEntity.getCaseTypeCode());
                field.setFieldKey(fieldEntity.getFieldKey());
                field.setLabel(fieldEntity.getLabel());
                field.setDataType(fieldEntity.getDataType());
                field.setRequired(fieldEntity.isRequired());
                field.setValidationRegex(fieldEntity.getValidationRegex());
                field.setSortOrder(fieldEntity.getSortOrder());
                return field;
            }).collect(Collectors.toList()));
        }

        if (entity.getStatuses() != null) {
            domain.setStatuses(entity.getStatuses().stream().map(statusEntity -> {
                CaseStatusDefinition status = new CaseStatusDefinition();
                status.setId(statusEntity.getId());
                status.setCaseTypeCode(statusEntity.getCaseTypeCode());
                status.setStatusCode(statusEntity.getStatusCode());
                status.setStatusName(statusEntity.getStatusName());
                status.setSortOrder(statusEntity.getSortOrder());
                status.setInitialStatus(statusEntity.isInitialStatus());
                status.setTerminalStatus(statusEntity.isTerminalStatus());
                return status;
            }).collect(Collectors.toList()));
        }

        if (entity.getApprovalMatrix() != null) {
            domain.setApprovalMatrix(entity.getApprovalMatrix().stream().map(levelEntity -> {
                ApprovalMatrix level = new ApprovalMatrix();
                level.setId(levelEntity.getId());
                level.setCaseTypeCode(levelEntity.getCaseTypeCode());
                level.setLevel(levelEntity.getLevel());
                level.setRequiredApproverRole(levelEntity.getRequiredApproverRole());
                level.setDescription(levelEntity.getDescription());
                return level;
            }).collect(Collectors.toList()));
        }

        return domain;
    }
}