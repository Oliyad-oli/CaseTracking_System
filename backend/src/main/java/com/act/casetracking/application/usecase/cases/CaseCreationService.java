package com.act.casetracking.application.usecase.cases;

import com.act.casetracking.application.port.CaseRepository;
import com.act.casetracking.application.port.CaseTypeRepository;
import com.act.casetracking.domain.aggregate.Case;
import com.act.casetracking.domain.exception.BusinessException;
import com.act.casetracking.domain.model.CaseStatusHistory;
import com.act.casetracking.domain.model.CaseType;
import com.act.casetracking.domain.model.CaseTypeField;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class CaseCreationService {

    private final CaseRepository caseRepository;
    private final CaseTypeRepository caseTypeRepository;

    public CaseCreationService(CaseRepository caseRepository, CaseTypeRepository caseTypeRepository) {
        this.caseRepository = caseRepository;
        this.caseTypeRepository = caseTypeRepository;
    }

    @Transactional
    public Case createCase(Case caseAggregate, String officerId) {
        // Validate case type exists
        CaseType caseType = caseTypeRepository.findByCode(caseAggregate.getCaseTypeCode())
                .orElseThrow(() -> new BusinessException("CASE_TYPE_NOT_FOUND",
                        "Case type with code '" + caseAggregate.getCaseTypeCode() + "' not found"));

        // Validate required dynamic fields
        validateDynamicFields(caseType, caseAggregate.getDynamicFields());

        // Generate unique case number
        String caseNumber = caseRepository.generateNextCaseNumber();
        while (caseRepository.existsByCaseNumber(caseNumber)) {
            caseNumber = caseRepository.generateNextCaseNumber();
        }
        caseAggregate.setCaseNumber(caseNumber);

        // Set creation metadata
        caseAggregate.setCreatedBy(officerId);
        caseAggregate.setCreatedAt(Instant.now());
        caseAggregate.setAssigningOfficerId(officerId);

        // Set initial status
        String initialStatus = caseType.getStatuses().stream()
                .filter(s -> s.isInitialStatus())
                .map(s -> s.getStatusCode())
                .findFirst()
                .orElse("DRAFT");
        caseAggregate.setStatus(initialStatus);

        // Add initial status history
        caseAggregate.addStatusHistory(new CaseStatusHistory(
                null, null, initialStatus, officerId, "Case created"));

        return caseRepository.save(caseAggregate);
    }

    @Transactional
    public Case submitCase(String caseNumber, String officerId) {
        Case caseAggregate = caseRepository.findByCaseNumber(caseNumber)
                .orElseThrow(() -> new BusinessException("CASE_NOT_FOUND",
                        "Case with number '" + caseNumber + "' not found"));

        if (!caseAggregate.isDraft()) {
            throw new BusinessException("CASE_NOT_DRAFT",
                    "Case is not in draft status");
        }

        caseAggregate.setDraft(false);
        caseAggregate.setStatus("SUBMITTED");
        caseAggregate.addStatusHistory(new CaseStatusHistory(
                caseAggregate.getId(), "DRAFT", "SUBMITTED", officerId, "Case submitted"));

        return caseRepository.save(caseAggregate);
    }

    @Transactional(readOnly = true)
    public List<Case> getDraftsByOfficer(String officerId) {
        return caseRepository.findDraftsByCreatedBy(officerId);
    }

    private void validateDynamicFields(CaseType caseType, Map<String, Object> dynamicFields) {
        if (caseType.getFields() == null || caseType.getFields().isEmpty()) {
            return;
        }

        for (CaseTypeField field : caseType.getFields()) {
            if (field.isRequired()) {
                Object value = dynamicFields != null ? dynamicFields.get(field.getFieldKey()) : null;
                if (value == null || value.toString().isBlank()) {
                    throw new BusinessException("REQUIRED_FIELD_MISSING",
                            "Required field '" + field.getFieldKey() + "' is missing");
                }
            }
        }
    }
}