package com.act.casetracking.api.controller;

import com.act.casetracking.api.dto.request.AssignCaseRequest;
import com.act.casetracking.api.dto.request.BatchAssignRequest;
import com.act.casetracking.api.dto.request.DeassignCaseRequest;
import com.act.casetracking.api.dto.request.UpdatePriorityRequest;
import com.act.casetracking.api.dto.response.WorkloadResponse;
import com.act.casetracking.application.usecase.cases.CaseAssignmentService;
import com.act.casetracking.domain.model.WorkloadView;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cases")
public class CaseAssignmentController {

    private final CaseAssignmentService caseAssignmentService;

    public CaseAssignmentController(CaseAssignmentService caseAssignmentService) {
        this.caseAssignmentService = caseAssignmentService;
    }

    @PostMapping("/{caseNumber}/assign")
    public ResponseEntity<Void> assignCase(
            @PathVariable String caseNumber,
            @Valid @RequestBody AssignCaseRequest request,
            @RequestAttribute("userId") String userId) {
        caseAssignmentService.assignCase(caseNumber, request.getOfficerOrTeamId(), "manual", request.getReason(), userId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/{caseNumber}/deassign")
    public ResponseEntity<Void> deassignCase(
            @PathVariable String caseNumber,
            @Valid @RequestBody DeassignCaseRequest request,
            @RequestAttribute("userId") String userId) {
        caseAssignmentService.deassignCase(caseNumber, request.getReason(), userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/batch-assign")
    public ResponseEntity<Void> batchAssign(@Valid @RequestBody BatchAssignRequest request,
                                            @RequestAttribute("userId") String userId) {
        caseAssignmentService.assignBatch(request.getCaseNumbers(), request.getOfficerOrTeamId(), "manual", request.getReason(), userId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{caseNumber}/priority")
    public ResponseEntity<Void> updatePriority(
            @PathVariable String caseNumber,
            @Valid @RequestBody UpdatePriorityRequest request,
            @RequestAttribute("userId") String userId) {
        caseAssignmentService.updatePriority(caseNumber, request.getPriority(), request.getReason(), userId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/workload/{officerId}")
    public ResponseEntity<WorkloadResponse> getWorkload(@PathVariable String officerId) {
        WorkloadView workloadView = caseAssignmentService.getWorkload(officerId);
        WorkloadResponse response = new WorkloadResponse(
                workloadView.getOfficerId(),
                workloadView.getOpenCaseCount(),
                workloadView.getOverdueCount(),
                workloadView.getCasesByType()
        );
        return ResponseEntity.ok(response);
    }
}
