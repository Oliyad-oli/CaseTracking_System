package com.act.casetracking.application.usecase.configuration;

import com.act.casetracking.application.port.CaseTypeRepository;
import com.act.casetracking.domain.exception.BusinessException;
import com.act.casetracking.domain.model.ApprovalMatrix;
import com.act.casetracking.domain.model.CaseStatusDefinition;
import com.act.casetracking.domain.model.CaseType;
import com.act.casetracking.domain.model.CaseTypeField;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CaseTypeConfigurationService {

    private final CaseTypeRepository caseTypeRepository;

    public CaseTypeConfigurationService(CaseTypeRepository caseTypeRepository) {
        this.caseTypeRepository = caseTypeRepository;
    }

    @Transactional
    public CaseType createCaseType(CaseType caseType) {
        if (caseTypeRepository.existsByCode(caseType.getCode())) {
            throw new BusinessException("CASE_TYPE_ALREADY_EXISTS",
                    "Case type with code '" + caseType.getCode() + "' already exists");
        }
        return caseTypeRepository.save(caseType);
    }

    @Transactional(readOnly = true)
    public List<CaseType> getAllCaseTypes() {
        return caseTypeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CaseType getCaseTypeByCode(String code) {
        return caseTypeRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException("CASE_TYPE_NOT_FOUND",
                        "Case type with code '" + code + "' not found"));
    }

    @Transactional
    public CaseType updateCaseType(String code, CaseType updatedCaseType) {
        CaseType existing = getCaseTypeByCode(code);
        existing.setName(updatedCaseType.getName());
        existing.setDescription(updatedCaseType.getDescription());
        existing.setActive(updatedCaseType.isActive());
        return caseTypeRepository.save(existing);
    }

    @Transactional
    public CaseType addField(String code, CaseTypeField field) {
        CaseType caseType = getCaseTypeByCode(code);
        field.setCaseTypeCode(code);
        caseType.addField(field);
        return caseTypeRepository.save(caseType);
    }

    @Transactional
    public CaseType addStatus(String code, CaseStatusDefinition status) {
        CaseType caseType = getCaseTypeByCode(code);
        status.setCaseTypeCode(code);
        caseType.addStatus(status);
        return caseTypeRepository.save(caseType);
    }

    @Transactional
    public CaseType addApprovalLevel(String code, ApprovalMatrix level) {
        CaseType caseType = getCaseTypeByCode(code);
        level.setCaseTypeCode(code);
        caseType.addApprovalLevel(level);
        return caseTypeRepository.save(caseType);
    }
}