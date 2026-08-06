package com.act.casetracking.api.controller;

import com.act.casetracking.api.dto.request.CaseSearchRequest;
import com.act.casetracking.application.usecase.cases.CaseEnquiryService;
import com.act.casetracking.domain.aggregate.Case;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cases")
public class CaseEnquiryController {

    private final CaseEnquiryService caseEnquiryService;

    public CaseEnquiryController(CaseEnquiryService caseEnquiryService) {
        this.caseEnquiryService = caseEnquiryService;
    }

    @GetMapping
    public ResponseEntity<Page<Case>> searchCases(
            @Valid CaseSearchRequest searchRequest,
            @RequestAttribute("userId") String userId,
            @RequestAttribute("role") String role) {
        Page<Case> cases = caseEnquiryService.searchCases(
                searchRequest.getStatus(),
                searchRequest.getTin(),
                searchRequest.getCaseType(),
                searchRequest.getAssignedOfficer(),
                searchRequest.getFromDate(),
                searchRequest.getToDate(),
                searchRequest.getPage(),
                searchRequest.getSize(),
                searchRequest.getSort()
        );
        return ResponseEntity.ok(cases);
    }

    @GetMapping("/{caseNumber}")
    public ResponseEntity<Case> getCaseByCaseNumber(
            @PathVariable String caseNumber,
            @RequestAttribute("userId") String userId,
            @RequestAttribute("role") String role) {
        Case caseDetail = caseEnquiryService.getCaseByCaseNumber(caseNumber);
        return ResponseEntity.ok(caseDetail);
    }

    @GetMapping("/my-cases")
    public ResponseEntity<?> getMyCases(@RequestAttribute("userId") String userId) {
        return ResponseEntity.ok(caseEnquiryService.getMyCases(userId));
    }

    @GetMapping("/drafts")
    public ResponseEntity<?> getDrafts(@RequestAttribute("userId") String userId) {
        return ResponseEntity.ok(caseEnquiryService.getDrafts(userId));
    }
}
