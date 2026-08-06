package com.act.casetracking.api.controller;

import com.act.casetracking.api.dto.request.CreateCaseRequest;
import com.act.casetracking.api.dto.response.CaseResponse;
import com.act.casetracking.application.usecase.cases.CaseCreationService;
import com.act.casetracking.domain.aggregate.Case;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/cases")
@Tag(name = "Case Creation", description = "Endpoints for creating and managing cases")
public class CaseController {

    private final CaseCreationService caseCreationService;

    public CaseController(CaseCreationService caseCreationService) {
        this.caseCreationService = caseCreationService;
    }

    @PostMapping
    @Operation(summary = "Create a new case")
    public ResponseEntity<Map<String, Object>> createCase(@Valid @RequestBody CreateCaseRequest request) {
        Case caseAggregate = new Case();
        caseAggregate.setCaseTypeCode(request.getCaseTypeCode());
        caseAggregate.setTitle(request.getTitle());
        caseAggregate.setTin(request.getTin());
        caseAggregate.setPriority(request.getPriority());
        caseAggregate.setDeadline(request.getDeadline());
        caseAggregate.setReasons(request.getReasons());
        caseAggregate.setInstructions(request.getInstructions());
        caseAggregate.setDraft(request.isDraft());
        caseAggregate.setDynamicFields(request.getDynamicFields());

        // For demo purposes, use a fixed officer ID since auth is not yet fully implemented
        Case created = caseCreationService.createCase(caseAggregate, "OFFICER-001");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(envelope(true, toResponse(created), null));
    }

    @PostMapping("/{caseNumber}/submit")
    @Operation(summary = "Submit a draft case")
    public ResponseEntity<Map<String, Object>> submitCase(@PathVariable String caseNumber) {
        Case submitted = caseCreationService.submitCase(caseNumber, "OFFICER-001");
        return ResponseEntity.ok(envelope(true, toResponse(submitted), null));
    }

    @GetMapping("/drafts")
    @Operation(summary = "Get drafts for the current officer")
    public ResponseEntity<Map<String, Object>> getDrafts() {
        List<CaseResponse> responses = caseCreationService.getDraftsByOfficer("OFFICER-001").stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(envelope(true, responses, null));
    }

    private CaseResponse toResponse(Case caseAggregate) {
        CaseResponse response = new CaseResponse();
        response.setId(caseAggregate.getId());
        response.setCaseNumber(caseAggregate.getCaseNumber());
        response.setCaseTypeCode(caseAggregate.getCaseTypeCode());
        response.setTitle(caseAggregate.getTitle());
        response.setTin(caseAggregate.getTin());
        response.setStatus(caseAggregate.getStatus());
        response.setPriority(caseAggregate.getPriority());
        response.setAssignedOfficerId(caseAggregate.getAssignedOfficerId());
        response.setAssigningOfficerId(caseAggregate.getAssigningOfficerId());
        response.setCreatedBy(caseAggregate.getCreatedBy());
        response.setCreatedAt(caseAggregate.getCreatedAt());
        response.setDeadline(caseAggregate.getDeadline());
        response.setReasons(caseAggregate.getReasons());
        response.setInstructions(caseAggregate.getInstructions());
        response.setOutcome(caseAggregate.getOutcome());
        response.setDraft(caseAggregate.isDraft());
        response.setClosedAt(caseAggregate.getClosedAt());
        response.setClosureReason(caseAggregate.getClosureReason());
        response.setDynamicFields(caseAggregate.getDynamicFields());

        if (caseAggregate.getAttachments() != null) {
            response.setAttachments(caseAggregate.getAttachments().stream().map(att -> {
                CaseResponse.CaseAttachmentResponse attResponse = new CaseResponse.CaseAttachmentResponse();
                attResponse.setId(att.getId());
                attResponse.setFileName(att.getFileName());
                attResponse.setStorageRef(att.getStorageRef());
                attResponse.setUploadedBy(att.getUploadedBy());
                attResponse.setUploadedAt(att.getUploadedAt());
                attResponse.setDocType(att.getDocType());
                return attResponse;
            }).collect(Collectors.toList()));
        }

        if (caseAggregate.getStatusHistory() != null) {
            response.setStatusHistory(caseAggregate.getStatusHistory().stream().map(sh -> {
                CaseResponse.CaseStatusHistoryResponse shResponse = new CaseResponse.CaseStatusHistoryResponse();
                shResponse.setFromStatus(sh.getFromStatus());
                shResponse.setToStatus(sh.getToStatus());
                shResponse.setChangedBy(sh.getChangedBy());
                shResponse.setChangedAt(sh.getChangedAt());
                shResponse.setReason(sh.getReason());
                return shResponse;
            }).collect(Collectors.toList()));
        }

        return response;
    }

    private Map<String, Object> envelope(boolean success, Object data, Object error) {
        return Map.of(
                "success", success,
                "data", data,
                "error", error,
                "timestamp", Instant.now().toString()
        );
    }
}