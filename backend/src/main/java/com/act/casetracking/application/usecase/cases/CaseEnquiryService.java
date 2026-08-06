package com.act.casetracking.application.usecase.cases;

import com.act.casetracking.application.port.CaseRepository;
import com.act.casetracking.domain.aggregate.Case;
import com.act.casetracking.domain.exception.BusinessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class CaseEnquiryService {

    private final CaseRepository caseRepository;

    public CaseEnquiryService(CaseRepository caseRepository) {
        this.caseRepository = caseRepository;
    }

    public Page<Case> searchCases(String status, String tin, String caseType, String assignedOfficer,
                                   LocalDateTime fromDate, LocalDateTime toDate, int page, int size, String sort) {
        Pageable pageable = createPageable(page, size, sort);
        return caseRepository.searchCases(status, tin, caseType, assignedOfficer, fromDate, toDate, pageable);
    }

    public Case getCaseByCaseNumber(String caseNumber) {
        return caseRepository.findByCaseNumber(caseNumber)
                .orElseThrow(() -> new BusinessException("CASE_NOT_FOUND", "Case not found: " + caseNumber));
    }

    public List<Case> getMyCases(String officerId) {
        return caseRepository.findByAssignedOfficerId(officerId);
    }

    public List<Case> getDrafts(String officerId) {
        return caseRepository.findByCreatedByAndIsDraftTrue(officerId);
    }

    private Pageable createPageable(int page, int size, String sort) {
        if (sort == null || sort.isEmpty()) {
            return PageRequest.of(page, size);
        }
        String[] sortParams = sort.split(",");
        if (sortParams.length == 2) {
            Sort.Direction direction = Sort.Direction.fromString(sortParams[1]);
            return PageRequest.of(page, size, Sort.by(direction, sortParams[0]));
        }
        return PageRequest.of(page, size);
    }
}
