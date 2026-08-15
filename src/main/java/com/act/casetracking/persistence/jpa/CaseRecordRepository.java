package com.act.casetracking.persistence.jpa;

import com.act.casetracking.domain.model.CaseCategory;
import com.act.casetracking.domain.model.CaseRecord;
import com.act.casetracking.domain.model.CaseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CaseRecordRepository extends JpaRepository<CaseRecord, UUID> {

    Optional<CaseRecord> findByCaseNumber(String caseNumber);

    @Query("SELECT c FROM CaseRecord c WHERE c.assignedOfficerId = :oid AND c.status != 'CLOSED'")
    java.util.List<CaseRecord> findByAssignedOfficerNotClosed(@Param("oid") UUID oid);

    @Query("SELECT c FROM CaseRecord c WHERE c.assigningOfficerId = :oid")
    java.util.List<CaseRecord> findByAssigningOfficer(UUID oid);

    @Query("SELECT c FROM CaseRecord c WHERE c.tin = :tin")
    Optional<CaseRecord> findByTin(String tin);

    @Query("SELECT c FROM CaseRecord c WHERE c.status = :status AND c.category = :cat")
    List<CaseRecord> findByStatusAndCategory(@Param("status") CaseStatus status, @Param("cat") CaseCategory cat);
}