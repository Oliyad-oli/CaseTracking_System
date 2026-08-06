package com.act.casetracking.persistence.jpa.repository;

import com.act.casetracking.persistence.jpa.entity.CaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface CaseJpaRepository extends JpaRepository<CaseEntity, Long> {
    Optional<CaseEntity> findByCaseNumber(String caseNumber);
    Page<CaseEntity> findByAssignedOfficerId(String assignedOfficerId, Pageable pageable);
    Page<CaseEntity> findByCreatedByAndIsDraftTrue(String createdBy, Pageable pageable);
    
    @Query("SELECT c FROM CaseEntity c WHERE " +
           "(:status IS NULL OR c.status = :status) AND " +
           "(:tin IS NULL OR c.tin = :tin) AND " +
           "(:caseType IS NULL OR c.caseType = :caseType) AND " +
           "(:assignedOfficer IS NULL OR c.assignedOfficerId = :assignedOfficer) AND " +
           "(:fromDate IS NULL OR c.createdAt >= :fromDate) AND " +
           "(:toDate IS NULL OR c.createdAt <= :toDate)")
    Page<CaseEntity> searchCases(@Param("status") String status,
                                  @Param("tin") String tin,
                                  @Param("caseType") String caseType,
                                  @Param("assignedOfficer") String assignedOfficer,
                                  @Param("fromDate") LocalDateTime fromDate,
                                  @Param("toDate") LocalDateTime toDate,
                                  Pageable pageable);
}
