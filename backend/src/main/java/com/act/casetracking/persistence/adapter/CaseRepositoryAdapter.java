package com.act.casetracking.persistence.adapter;

import com.act.casetracking.application.port.CaseRepository;
import com.act.casetracking.domain.aggregate.Case;
import com.act.casetracking.persistence.jpa.entity.CaseEntity;
import com.act.casetracking.persistence.jpa.repository.CaseJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class CaseRepositoryAdapter implements CaseRepository {

    private final CaseJpaRepository caseJpaRepository;

    public CaseRepositoryAdapter(CaseJpaRepository caseJpaRepository) {
        this.caseJpaRepository = caseJpaRepository;
    }

    @Override
    public Optional<Case> findByCaseNumber(String caseNumber) {
        return caseJpaRepository.findByCaseNumber(caseNumber)
                .map(this::toDomain);
    }

    @Override
    public List<Case> findByAssignedOfficerId(String assignedOfficerId) {
        return caseJpaRepository.findByAssignedOfficerId(assignedOfficerId, Pageable.unpaged()).getContent()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Case> findByCreatedByAndIsDraftTrue(String createdBy) {
        return caseJpaRepository.findByCreatedByAndIsDraftTrue(createdBy, Pageable.unpaged()).getContent()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Case save(Case caseAggregate) {
        CaseEntity entity = toEntity(caseAggregate);
        CaseEntity saved = caseJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Page<Case> searchCases(String status, String tin, String caseType, String assignedOfficer,
                                   LocalDateTime fromDate, LocalDateTime toDate, Pageable pageable) {
        return caseJpaRepository.searchCases(status, tin, caseType, assignedOfficer, fromDate, toDate, pageable)
                .map(this::toDomain);
    }

    private Case toDomain(CaseEntity entity) {
        Case caseAggregate = new Case();
        caseAggregate.setId(entity.getId());
        caseAggregate.setCaseNumber(entity.getCaseNumber());
        caseAggregate.setCaseType(entity.getCaseType());
        caseAggregate.setTitle(entity.getTitle());
        caseAggregate.setTin(entity.getTin());
        caseAggregate.setStatus(entity.getStatus());
        caseAggregate.setPriority(entity.getPriority());
        caseAggregate.setAssignedOfficerId(entity.getAssignedOfficerId());
        caseAggregate.setAssigningOfficerId(entity.getAssigningOfficerId());
        caseAggregate.setCreatedBy(entity.getCreatedBy());
        caseAggregate.setCreatedAt(entity.getCreatedAt());
        caseAggregate.setDeadline(entity.getDeadline());
        caseAggregate.setIsDraft(entity.getIsDraft());
        caseAggregate.setClosedAt(entity.getClosedAt());
        caseAggregate.setClosureReason(entity.getClosureReason());
        return caseAggregate;
    }

    private CaseEntity toEntity(Case caseAggregate) {
        CaseEntity entity = new CaseEntity();
        entity.setId(caseAggregate.getId());
        entity.setCaseNumber(caseAggregate.getCaseNumber());
        entity.setCaseType(caseAggregate.getCaseType());
        entity.setTitle(caseAggregate.getTitle());
        entity.setTin(caseAggregate.getTin());
        entity.setStatus(caseAggregate.getStatus());
        entity.setPriority(caseAggregate.getPriority());
        entity.setAssignedOfficerId(caseAggregate.getAssignedOfficerId());
        entity.setAssigningOfficerId(caseAggregate.getAssigningOfficerId());
        entity.setCreatedBy(caseAggregate.getCreatedBy());
        entity.setCreatedAt(caseAggregate.getCreatedAt());
        entity.setDeadline(caseAggregate.getDeadline());
        entity.setIsDraft(caseAggregate.getIsDraft());
        entity.setClosedAt(caseAggregate.getClosedAt());
        entity.setClosureReason(caseAggregate.getClosureReason());
        return entity;
    }
}
