package com.act.casetracking.persistence.jpa.repository;

import com.act.casetracking.persistence.jpa.entity.CasePriorityHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CasePriorityHistoryJpaRepository extends JpaRepository<CasePriorityHistoryEntity, Long> {
}
