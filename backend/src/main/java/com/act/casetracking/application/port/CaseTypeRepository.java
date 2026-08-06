package com.act.casetracking.application.port;

import com.act.casetracking.domain.model.CaseType;

import java.util.List;
import java.util.Optional;

public interface CaseTypeRepository {
    CaseType save(CaseType caseType);
    Optional<CaseType> findByCode(String code);
    List<CaseType> findAll();
    boolean existsByCode(String code);
    void deleteByCode(String code);
}