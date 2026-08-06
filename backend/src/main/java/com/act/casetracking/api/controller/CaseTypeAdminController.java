package com.act.casetracking.api.controller;

import com.act.casetracking.api.dto.request.AddApprovalMatrixRequest;
import com.act.casetracking.api.dto.request.AddCaseTypeFieldRequest;
import com.act.casetracking.api.dto.request.AddCaseTypeStatusRequest;
import com.act.casetracking.api.dto.request.CreateCaseTypeRequest;
import com.act.casetracking.api.dto.response.CaseTypeResponse;
import com.act.casetracking.application.usecase.configuration.CaseTypeConfigurationService;
import com.act.casetracking.domain.model.ApprovalMatrix;
import com.act.casetracking.domain.model.CaseStatusDefinition;
import com.act.casetracking.domain.model.CaseType;
import com.act.casetracking.domain.model.CaseTypeField;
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
@RequestMapping("/api/v1/admin/case-types")
@Tag(name = "Case Type Configuration", description = "Admin endpoints for managing case types")
public class CaseTypeAdminController {

    private final CaseTypeConfigurationService configurationService;

    public CaseTypeAdminController(CaseTypeConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @PostMapping
    @Operation(summary = "Create a new case type")
    public ResponseEntity<Map<String, Object>> createCaseType(@Valid @RequestBody CreateCaseTypeRequest request) {
        CaseType caseType = new CaseType(request.getCode(), request.getName(), request.getDescription(), request.isActive());
        CaseType created = configurationService.createCaseType(caseType);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(envelope(true, toResponse(created), null));
    }

    @GetMapping
    @Operation(summary = "Get all case types")
    public ResponseEntity<Map<String, Object>> getAllCaseTypes() {
        List<CaseTypeResponse> responses = configurationService.getAllCaseTypes().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(envelope(true, responses, null));
    }

    @GetMapping("/{code}")
    @Operation(summary = "Get a case type by code")
    public ResponseEntity<Map<String, Object>> getCaseTypeByCode(@PathVariable String code) {
        CaseType caseType = configurationService.getCaseTypeByCode(code);
        return ResponseEntity.ok(envelope(true, toResponse(caseType), null));
    }

    @PutMapping("/{code}")
    @Operation(summary = "Update a case type")
    public ResponseEntity<Map<String, Object>> updateCaseType(@PathVariable String code,
                                                              @Valid @RequestBody CreateCaseTypeRequest request) {
        CaseType caseType = new CaseType(request.getCode(), request.getName(), request.getDescription(), request.isActive());
        CaseType updated = configurationService.updateCaseType(code, caseType);
        return ResponseEntity.ok(envelope(true, toResponse(updated), null));
    }

    @PostMapping("/{code}/fields")
    @Operation(summary = "Add a custom field to a case type")
    public ResponseEntity<Map<String, Object>> addField(@PathVariable String code,
                                                        @Valid @RequestBody AddCaseTypeFieldRequest request) {
        CaseTypeField field = new CaseTypeField(code, request.getFieldKey(), request.getLabel(),
                request.getDataType(), request.isRequired(), request.getValidationRegex(), request.getSortOrder());
        CaseType updated = configurationService.addField(code, field);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(envelope(true, toResponse(updated), null));
    }

    @PostMapping("/{code}/statuses")
    @Operation(summary = "Add a status to a case type")
    public ResponseEntity<Map<String, Object>> addStatus(@PathVariable String code,
                                                         @Valid @RequestBody AddCaseTypeStatusRequest request) {
        CaseStatusDefinition status = new CaseStatusDefinition(code, request.getStatusCode(),
                request.getStatusName(), request.getSortOrder(), request.isInitialStatus(), request.isTerminalStatus());
        CaseType updated = configurationService.addStatus(code, status);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(envelope(true, toResponse(updated), null));
    }

    @PostMapping("/{code}/approval-matrix")
    @Operation(summary = "Add an approval level to a case type")
    public ResponseEntity<Map<String, Object>> addApprovalLevel(@PathVariable String code,
                                                                @Valid @RequestBody AddApprovalMatrixRequest request) {
        ApprovalMatrix level = new ApprovalMatrix(code, request.getLevel(),
                request.getRequiredApproverRole(), request.getDescription());
        CaseType updated = configurationService.addApprovalLevel(code, level);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(envelope(true, toResponse(updated), null));
    }

    private CaseTypeResponse toResponse(CaseType caseType) {
        CaseTypeResponse response = new CaseTypeResponse();
        response.setCode(caseType.getCode());
        response.setName(caseType.getName());
        response.setDescription(caseType.getDescription());
        response.setActive(caseType.isActive());

        if (caseType.getFields() != null) {
            response.setFields(caseType.getFields().stream().map(field -> {
                CaseTypeResponse.CaseTypeFieldResponse fieldResponse = new CaseTypeResponse.CaseTypeFieldResponse();
                fieldResponse.setFieldKey(field.getFieldKey());
                fieldResponse.setLabel(field.getLabel());
                fieldResponse.setDataType(field.getDataType());
                fieldResponse.setRequired(field.isRequired());
                fieldResponse.setValidationRegex(field.getValidationRegex());
                fieldResponse.setSortOrder(field.getSortOrder());
                return fieldResponse;
            }).collect(Collectors.toList()));
        }

        if (caseType.getStatuses() != null) {
            response.setStatuses(caseType.getStatuses().stream().map(status -> {
                CaseTypeResponse.CaseStatusResponse statusResponse = new CaseTypeResponse.CaseStatusResponse();
                statusResponse.setStatusCode(status.getStatusCode());
                statusResponse.setStatusName(status.getStatusName());
                statusResponse.setSortOrder(status.getSortOrder());
                statusResponse.setInitialStatus(status.isInitialStatus());
                statusResponse.setTerminalStatus(status.isTerminalStatus());
                return statusResponse;
            }).collect(Collectors.toList()));
        }

        if (caseType.getApprovalMatrix() != null) {
            response.setApprovalMatrix(caseType.getApprovalMatrix().stream().map(level -> {
                CaseTypeResponse.ApprovalMatrixResponse levelResponse = new CaseTypeResponse.ApprovalMatrixResponse();
                levelResponse.setLevel(level.getLevel());
                levelResponse.setRequiredApproverRole(level.getRequiredApproverRole());
                levelResponse.setDescription(level.getDescription());
                return levelResponse;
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