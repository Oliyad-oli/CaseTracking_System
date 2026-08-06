package com.act.casetracking.persistence.adapter;

import com.act.casetracking.application.port.AssignmentRepository;
import com.act.casetracking.domain.model.CaseAssignmentHistory;
import com.act.casetracking.domain.model.CasePriorityHistory;
import com.act.casetracking.domain.model.WorkloadView;
import com.act.casetracking.persistence.jpa.entity.CaseAssignmentHistoryEntity;
import com.act.casetracking.persistence.jpa.entity.CasePriorityHistoryEntity;
import com.act.casetracking.persistence.jpa.repository.CaseAssignmentHistoryJpaRepository;
import com.act.casetracking.persistence.jpa.repository.CasePriorityHistoryJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class AssignmentRepositoryAdapter implements AssignmentRepository {

    private final CaseAssignmentHistoryJpaRepository assignmentHistoryRepo;
    private final CasePriorityHistoryJpaRepository priorityHistoryRepo;

    public AssignmentRepositoryAdapter(CaseAssignmentHistoryJpaRepository assignmentHistoryRepo, CasePriorityHistoryJpaRepository priorityHistoryRepo) {
        this.assignmentHistoryRepo = assignmentHistoryRepo;
        this.priorityHistoryRepo = priorityHistoryRepo;
    }

    @Override
    public void saveAssignmentHistory(CaseAssignmentHistory history) {
        CaseAssignmentHistoryEntity entity = new CaseAssignmentHistoryEntity();
        entity.setCaseId(history.getCaseId());
        entity.setAssignedOfficerId(history.getAssignedOfficerId());
        entity.setAssigningOfficerId(history.getAssigningOfficerId());
        entity.setReason(history.getReason());
        entity.setAction(history.getAction());
        entity.setAssignedAt(history.getAssignedAt());
        assignmentHistoryRepo.save(entity);
    }

    @Override
    public void savePriorityHistory(CasePriorityHistory history) {
        CasePriorityHistoryEntity entity = new CasePriorityHistoryEntity();
        entity.setCaseId(history.getCaseId());
        entity.setOldPriority(history.getOldPriority());
        entity.setNewPriority(history.getNewPriority());
        entity.setChangedBy(history.getChangedBy());
        entity.setReason(history.getReason());
        entity.setChangedAt(history.getChangedAt());
        priorityHistoryRepo.save(entity);
    }

    @Override
    public List<CaseAssignmentHistory> findAssignmentHistoryByCaseId(Long caseId) {
        return assignmentHistoryRepo.findAll().stream()
                .filter(e -> e.getCaseId().equals(caseId))
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<CasePriorityHistory> findPriorityHistoryByCaseId(Long caseId) {
        return priorityHistoryRepo.findAll().stream()
                .filter(e -> e.getCaseId().equals(caseId))
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public WorkloadView getWorkload(String officerId) {
        return new WorkloadView(officerId, 0, 0, null);
    }

    private CaseAssignmentHistory toDomain(CaseAssignmentHistoryEntity entity) {
        CaseAssignmentHistory history = new CaseAssignmentHistory();
        history.setId(entity.getId());
        history.setCaseId(entity.getCaseId());
        history.setAssignedOfficerId(entity.getAssignedOfficerId());
        history.setAssigningOfficerId(entity.getAssigningOfficerId());
        history.setReason(entity.getReason());
        history.setAction(entity.getAction());
        history.setAssignedAt(entity.getAssignedAt());
        return history;
    }

    private CasePriorityHistory toDomain(CasePriorityHistoryEntity entity) {
        CasePriorityHistory history = new CasePriorityHistory();
        history.setId(entity.getId());
        history.setCaseId(entity.getCaseId());
        history.setOldPriority(entity.getOldPriority());
        history.setNewPriority(entity.getNewPriority());
        history.setChangedBy(entity.getChangedBy());
        history.setReason(entity.getReason());
        history.setChangedAt(entity.getChangedAt());
        return history;
    }
}
