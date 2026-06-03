package com.smemanager.controller;

import com.smemanager.dto.CohortRequestDto;
import com.smemanager.dto.SmeDto;
import com.smemanager.dto.SmeResponseDto;
import com.smemanager.service.CohortRequestService;
import com.smemanager.service.SmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CohortRequestController {

    @Autowired
    private CohortRequestService cohortService;
    @Autowired
    private SmeService smeService;

    // ── POC endpoints ─────────────────────────────────────────────────────────

    @PostMapping("/poc/requests")
    public ResponseEntity<CohortRequestDto.Response> create(
            @RequestBody CohortRequestDto.CreateRequest req,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cohortService.createRequest(req, ud.getUsername()));
    }

    @GetMapping("/poc/requests")
    public ResponseEntity<List<CohortRequestDto.Response>> getMyRequests(
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(cohortService.getRequestsByPoc(ud.getUsername()));
    }

    @GetMapping("/poc/requests/{id}")
    public ResponseEntity<CohortRequestDto.Response> getMyRequest(@PathVariable Long id) {
        return ResponseEntity.ok(cohortService.getRequestById(id));
    }

    /**
     * FIX BUG 1: POC-accessible SME lookup endpoint
     * Previously called /admin/smes/available which POCs cannot access.
     * Now routed under /poc/smes/available — allowed by SecurityConfig.
     */
    /**
     * BUG 1 FIX — complete:
     * Frontend sends ?specialties=Java,Python  (one comma-joined string via HttpParams.set).
     * Spring's List<String> binding splits on '&', so it would receive ["Java,Python"] as a
     * single element — matching nothing in the JPQL IN clause.
     * Fix: accept a plain String, split on ',' server-side, then query.
     */
    @GetMapping("/poc/smes/available")
    public ResponseEntity<List<SmeDto.Summary>> getAvailableSmes(
            @RequestParam String[] specialties) {
        List<String> list = Arrays.stream(specialties)
                .map(String::trim)
                .map(String::toLowerCase)   // match LOWER(sp) in JPQL
                .filter(s -> !s.isEmpty())
                .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(smeService.findAvailableBySpecialties(list));
    }

    // ── Admin endpoints ───────────────────────────────────────────────────────

    @GetMapping("/admin/requests")
    public ResponseEntity<List<CohortRequestDto.Response>> getAllRequests() {
        return ResponseEntity.ok(cohortService.getAllRequests());
    }

    @GetMapping("/admin/requests/pending")
    public ResponseEntity<List<CohortRequestDto.Response>> getPending() {
        return ResponseEntity.ok(cohortService.getPendingRequests());
    }

    @GetMapping("/admin/requests/{id}")
    public ResponseEntity<CohortRequestDto.Response> getById(@PathVariable Long id) {
        return ResponseEntity.ok(cohortService.getRequestById(id));
    }

    @PostMapping("/admin/requests/{id}/decision")
    public ResponseEntity<CohortRequestDto.Response> processDecision(
            @PathVariable Long id,
            @RequestBody CohortRequestDto.ApprovalDecision decision,
            @AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(cohortService.processApproval(id, decision, ud.getUsername()));
    }

    @PostMapping("/admin/requests/{cohortId}/smes/{smeId}/reping")
    public ResponseEntity<Void> rePing(
            @PathVariable Long cohortId,
            @PathVariable Long smeId,
            @AuthenticationPrincipal UserDetails ud) {
        cohortService.rePing(cohortId, smeId, ud.getUsername());
        return ResponseEntity.ok().build();
    }

    // ── SME Response (public) ─────────────────────────────────────────────────

    @GetMapping("/sme-responses/token/{token}")
    public ResponseEntity<?> getByToken(@PathVariable String token) {
        var resp = cohortService.getResponseByToken(token);
        SmeResponseDto.Response dto = new SmeResponseDto.Response();
        dto.setId(resp.getId());
        dto.setSmeId(resp.getSme().getId());
        dto.setSmeName(resp.getSme().getFullName());
        dto.setSmeEmail(resp.getSme().getEmail());
        dto.setSmeSpecialties(resp.getSme().getSpecialties());
        dto.setResponseStatus(resp.getResponseStatus());
        dto.setCohortId(resp.getCohortRequest().getCohortId());
        dto.setPingSentAt(resp.getPingSentAt());
        dto.setTokenExpiresAt(resp.getTokenExpiresAt());
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/sme-responses/respond")
    public ResponseEntity<String> respond(@RequestBody SmeResponseDto.RespondRequest req) {
        return ResponseEntity.ok(cohortService.handleSmeResponse(req));
    }
}
