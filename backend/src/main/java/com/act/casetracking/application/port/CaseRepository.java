package com.act.casetracking.application.port;

import com.act.casetracking.domain.aggregate.Case;

import java.util.List;
import java.util.Optional;

public interface CaseRepository {
    Case save(Case caseAggregate);
    Optional<Case> findById(Long id);
    Optional<Case> findByCaseNumber(String caseNumber);
    List<Case> findAll();
    List<Case> findDraftsByCreatedBy(String createdBy);
    boolean existsByCaseNumber(String caseNumber);
    String generateNextCaseNumber();
}