package com.act.casetracking.application.port;

import com.act.casetracking.domain.aggregate.Case;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CaseRepository {
    Optional<Case> findByCaseNumber(String caseNumber);
    List<Case> findByAssignedOfficerId(String assignedOfficerId);
    List<Case> findByCreatedByAndIsDraftTrue(String createdBy);
    Case save(Case caseAggregate);
    Page<Case> searchCases(String status, String tin, String caseType, String assignedOfficer,
                           LocalDateTime fromDate, LocalDateTime toDate, Pageable pageable);
}
