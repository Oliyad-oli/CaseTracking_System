package com.act.casetracking.persistence.jpa.repository;

import com.act.casetracking.persistence.jpa.entity.CaseTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CaseTypeJpaRepository extends JpaRepository<CaseTypeEntity, Long> {
    Optional<CaseTypeEntity> findByCode(String code);
    boolean existsByCode(String code);
    void deleteByCode(String code);
}