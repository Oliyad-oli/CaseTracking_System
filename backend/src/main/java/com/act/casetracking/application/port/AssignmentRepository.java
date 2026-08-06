package com.act.casetracking.application.port;

import com.act.casetracking.domain.model.CaseAssignmentHistory;
import com.act.casetracking.domain.model.CasePriorityHistory;
import com.act.casetracking.domain.model.WorkloadView;

import java.util.List;

public interface AssignmentRepository {
    void saveAssignmentHistory(CaseAssignmentHistory history);
    void savePriorityHistory(CasePriorityHistory history);
    List<CaseAssignmentHistory> findAssignmentHistoryByCaseId(Long caseId);
    List<CasePriorityHistory> findPriorityHistoryByCaseId(Long caseId);
    WorkloadView getWorkload(String officerId);
}
