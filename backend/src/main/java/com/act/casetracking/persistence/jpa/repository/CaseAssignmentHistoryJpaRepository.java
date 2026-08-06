package com.act.casetracking.persistence.jpa.repository;

import com.act.casetracking.persistence.jpa.entity.CaseAssignmentHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CaseAssignmentHistoryJpaRepository extends JpaRepository<CaseAssignmentHistoryEntity, Long> {
}
