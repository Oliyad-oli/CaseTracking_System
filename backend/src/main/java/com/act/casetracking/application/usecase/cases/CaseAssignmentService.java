package com.act.casetracking.application.usecase.cases;

import com.act.casetracking.application.port.AssignmentRepository;
import com.act.casetracking.application.port.CaseRepository;
import com.act.casetracking.domain.aggregate.Case;
import com.act.casetracking.domain.exception.BusinessException;
import com.act.casetracking.domain.model.CaseAssignmentHistory;
import com.act.casetracking.domain.model.CasePriorityHistory;
import com.act.casetracking.domain.model.WorkloadView;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CaseAssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CaseRepository caseRepository;

    public CaseAssignmentService(AssignmentRepository assignmentRepository, CaseRepository caseRepository) {
        this.assignmentRepository = assignmentRepository;
        this.caseRepository = caseRepository;
    }

    public Case assignCase(String caseNumber, String officerOrTeamId, String assignmentType, String reason, String assigningOfficerId) {
        Case caseAggregate = caseRepository.findByCaseNumber(caseNumber)
                .orElseThrow(() -> new BusinessException("CASE_NOT_FOUND", "Case not found: " + caseNumber));

        String oldOfficer = caseAggregate.getAssignedOfficerId();
        caseAggregate.setAssignedOfficerId(officerOrTeamId);
        caseAggregate.setAssigningOfficerId(assigningOfficerId);

        String action = (oldOfficer == null) ? "ASSIGN" : "REASSIGN";
        CaseAssignmentHistory history = new CaseAssignmentHistory(
                caseAggregate.getId(), officerOrTeamId, assigningOfficerId, reason, action);
        assignmentRepository.saveAssignmentHistory(history);

        return caseRepository.save(caseAggregate);
    }

    public Case deassignCase(String caseNumber, String reason, String assigningOfficerId) {
        Case caseAggregate = caseRepository.findByCaseNumber(caseNumber)
                .orElseThrow(() -> new BusinessException("CASE_NOT_FOUND", "Case not found: " + caseNumber));

        caseAggregate.setAssignedOfficerId(null);
        caseAggregate.setAssigningOfficerId(assigningOfficerId);

        CaseAssignmentHistory history = new CaseAssignmentHistory(
                caseAggregate.getId(), null, assigningOfficerId, reason, "DEASSIGN");
        assignmentRepository.saveAssignmentHistory(history);

        return caseRepository.save(caseAggregate);
    }

    public List<Case> assignBatch(List<String> caseNumbers, String officerOrTeamId, String assignmentType, String reason, String assigningOfficerId) {
        return caseNumbers.stream()
                .map(cn -> assignCase(cn, officerOrTeamId, assignmentType, reason, assigningOfficerId))
                .collect(Collectors.toList());
    }

    public Case updatePriority(String caseNumber, String priority, String reason, String assigningOfficerId) {
        Case caseAggregate = caseRepository.findByCaseNumber(caseNumber)
                .orElseThrow(() -> new BusinessException("CASE_NOT_FOUND", "Case not found: " + caseNumber));

        String oldPriority = caseAggregate.getPriority();
        caseAggregate.setPriority(priority);

        CasePriorityHistory history = new CasePriorityHistory(
                caseAggregate.getId(), oldPriority, priority, assigningOfficerId, reason);
        assignmentRepository.savePriorityHistory(history);

        return caseRepository.save(caseAggregate);
    }

    public WorkloadView getWorkload(String officerId) {
        return assignmentRepository.getWorkload(officerId);
    }
}
