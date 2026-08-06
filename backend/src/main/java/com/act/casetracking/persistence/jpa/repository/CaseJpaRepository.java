package com.act.casetracking.persistence.jpa.repository;

import com.act.casetracking.persistence.jpa.entity.CaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CaseJpaRepository extends JpaRepository<CaseEntity, Long> {
    Optional<CaseEntity> findByCaseNumber(String caseNumber);
    boolean existsByCaseNumber(String caseNumber);
    List<CaseEntity> findByCreatedByAndIsDraftTrue(String createdBy);

    @Query("SELECT COUNT(c) FROM CaseEntity c")
    long countAllCases();
}