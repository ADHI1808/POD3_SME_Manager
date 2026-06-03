package com.smemanager.service;

import com.smemanager.dto.CohortRequestDto;
import com.smemanager.dto.SmeResponseDto;
import com.smemanager.entity.CohortRequest;
import com.smemanager.entity.Sme;
import com.smemanager.entity.SmeResponse;
import com.smemanager.entity.User;
import com.smemanager.enums.AvailabilityStatus;
import com.smemanager.enums.RequestStatus;
import com.smemanager.enums.SmeResponseStatus;
import com.smemanager.exception.ResourceNotFoundException;
import com.smemanager.repository.CohortRequestRepository;
import com.smemanager.repository.SmeRepository;
import com.smemanager.repository.SmeResponseRepository;
import com.smemanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class CohortRequestService {

    @Autowired private CohortRequestRepository cohortRepo;
    @Autowired private SmeRepository           smeRepo;
    @Autowired private SmeResponseRepository   responseRepo;
    @Autowired private UserRepository          userRepo;
    @Autowired private SmeService              smeService;
    @Autowired private NotificationService     notificationService;
    @Autowired private ActivityLogService      logService;

    public CohortRequestDto.Response createRequest(CohortRequestDto.CreateRequest req, String pocEmail) {
        User poc = userRepo.findByEmail(pocEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + pocEmail));

        List<Sme> proposed = req.getProposedSmeIds().stream()
                .map(smeService::findEntityById).collect(Collectors.toList());

        CohortRequest cohort = new CohortRequest();
        cohort.setCohortId(generateCohortId());
        cohort.setEvaluationType(req.getEvaluationType());
        cohort.setRequiredSpecialties(req.getRequiredSpecialties());
        cohort.setSmesRequired(req.getSmesRequired());
        cohort.setParticipantCount(req.getParticipantCount());
        cohort.setPreferredDateFrom(req.getPreferredDateFrom());
        cohort.setPreferredDateTo(req.getPreferredDateTo());
        cohort.setSlotDuration(req.getSlotDuration());
        cohort.setMode(req.getMode());
        cohort.setPriority(req.getPriority() != null ? req.getPriority() : "MEDIUM");
        cohort.setNotes(req.getNotes());
        cohort.setPoc(poc);
        cohort.setProposedSmes(proposed);
        cohort.setStatus(RequestStatus.SUBMITTED);
        cohort = cohortRepo.save(cohort);
        logService.log("REQUEST_SUBMITTED", cohort.getCohortId() + " submitted", pocEmail, cohort.getCohortId());
        return toResponse(cohort);
    }

    public CohortRequestDto.Response processApproval(Long id,
                                                      CohortRequestDto.ApprovalDecision decision,
                                                      String adminEmail) {
        CohortRequest cohort = findEntityById(id);
        switch (decision.getDecision().toUpperCase()) {
            case "APPROVE": {
                cohort.setAdminNote(decision.getAdminNote());
                cohort.setApprovedAt(LocalDateTime.now());
                if (decision.getSelectedSmeIds() != null && !decision.getSelectedSmeIds().isEmpty()) {
                    List<Sme> selected = decision.getSelectedSmeIds().stream()
                            .map(smeService::findEntityById).collect(Collectors.toList());
                    cohort.setProposedSmes(selected);
                }
                cohort = cohortRepo.save(cohort);
                sendFirstPings(cohort, adminEmail);
                logService.log("REQUEST_APPROVED", cohort.getCohortId() + " approved", adminEmail, cohort.getCohortId());
                break;
            }
            case "REJECT": {
                cohort.setStatus(RequestStatus.REJECTED);
                cohort.setAdminNote(decision.getAdminNote());
                cohortRepo.save(cohort);
                logService.log("REQUEST_REJECTED", cohort.getCohortId() + " rejected", adminEmail, cohort.getCohortId());
                break;
            }
            case "REQUEST_CHANGES": {
                cohort.setStatus(RequestStatus.CHANGES_REQUESTED);
                cohort.setAdminNote(decision.getAdminNote());
                cohortRepo.save(cohort);
                break;
            }
            default: throw new IllegalArgumentException("Invalid decision: " + decision.getDecision());
        }
        return toResponse(cohort);
    }

    private void sendFirstPings(CohortRequest cohort, String adminEmail) {
        for (Sme sme : cohort.getProposedSmes()) {
            SmeResponse sr = new SmeResponse();
            sr.setCohortRequest(cohort);
            sr.setSme(sme);
            sr.setResponseStatus(SmeResponseStatus.PENDING);
            sr.setResponseToken(UUID.randomUUID().toString());
            sr.setPingSentAt(LocalDateTime.now());
            sr.setTokenExpiresAt(LocalDateTime.now().plusDays(3));
            responseRepo.save(sr);
            sme.setAvailabilityStatus(AvailabilityStatus.PENDING);
            smeRepo.save(sme);
            notificationService.sendFirstPing(sme, cohort, sr.getResponseToken());
            logService.log("PING_SENT", "Ping sent to " + sme.getFullName(), adminEmail, sme.getFullName());
        }
        cohort.setStatus(RequestStatus.APPROVED);
        cohort.setPingsSentAt(LocalDateTime.now());
        cohortRepo.save(cohort);
    }

    public String handleSmeResponse(SmeResponseDto.RespondRequest req) {
        SmeResponse sr = responseRepo.findByResponseToken(req.getToken())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid token"));
        if (sr.getTokenExpiresAt().isBefore(LocalDateTime.now()))
            throw new IllegalStateException("Response link expired");
        if (sr.getResponseStatus() != SmeResponseStatus.PENDING)
            throw new IllegalStateException("Already responded");

        Sme sme = sr.getSme();
        CohortRequest cohort = sr.getCohortRequest();
        switch (req.getDecision().toUpperCase()) {
            case "ACCEPT": {
                sr.setResponseStatus(SmeResponseStatus.ACCEPTED);
                sr.setPreferredDate(req.getPreferredDate());
                sme.setAvailabilityStatus(AvailabilityStatus.BOOKED);
                sme.setLastBooked(LocalDate.now());
                logService.log("SME_ACCEPTED", sme.getFullName() + " accepted " + cohort.getCohortId(), sme.getEmail(), sme.getFullName());
                break;
            }
            case "DECLINE": {
                sr.setResponseStatus(SmeResponseStatus.DECLINED);
                sr.setDeclineReason(req.getDeclineReason());
                sme.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
                logService.log("SME_DECLINED", sme.getFullName() + " declined " + cohort.getCohortId(), sme.getEmail(), sme.getFullName());
                break;
            }
            default: throw new IllegalArgumentException("Invalid decision: " + req.getDecision());
        }
        sr.setRespondedAt(LocalDateTime.now());
        responseRepo.save(sr);
        smeRepo.save(sme);
        checkAndUpdateCohortStatus(cohort);
        return req.getDecision().equalsIgnoreCase("ACCEPT") ? "accepted" : "declined";
    }

    public void rePing(Long cohortId, Long smeId, String adminEmail) {
        CohortRequest cohort = findEntityById(cohortId);
        Sme sme = smeService.findEntityById(smeId);
        SmeResponse existing = responseRepo
                .findByCohortRequestIdAndResponseStatus(cohortId, SmeResponseStatus.PENDING)
                .stream().filter(r -> r.getSme().getId().equals(smeId)).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Pending response not found"));
        existing.setResponseToken(UUID.randomUUID().toString());
        existing.setPingSentAt(LocalDateTime.now());
        existing.setTokenExpiresAt(LocalDateTime.now().plusDays(3));
        responseRepo.save(existing);
        notificationService.sendFirstPing(sme, cohort, existing.getResponseToken());
        logService.log("REPINGED", "Re-ping sent to " + sme.getFullName(), adminEmail, sme.getFullName());
    }

    private void checkAndUpdateCohortStatus(CohortRequest cohort) {
        long accepted = responseRepo.findByCohortRequestId(cohort.getId())
                .stream().filter(r -> r.getResponseStatus() == SmeResponseStatus.ACCEPTED).count();
        if (accepted >= cohort.getSmesRequired()) {
            cohort.setStatus(RequestStatus.CONFIRMED);
            cohortRepo.save(cohort);
        }
    }

    @Transactional(readOnly = true)
    public List<CohortRequestDto.Response> getAllRequests() {
        return cohortRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CohortRequestDto.Response> getRequestsByPoc(String pocEmail) {
        User poc = userRepo.findByEmail(pocEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + pocEmail));
        return cohortRepo.findByPocOrderByCreatedAtDesc(poc).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CohortRequestDto.Response> getPendingRequests() {
        return cohortRepo.findByStatus(RequestStatus.SUBMITTED).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CohortRequestDto.Response getRequestById(Long id) { return toResponse(findEntityById(id)); }

    @Transactional(readOnly = true)
    public SmeResponse getResponseByToken(String token) {
        return responseRepo.findByResponseToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Token not found"));
    }

    private CohortRequest findEntityById(Long id) {
        return cohortRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cohort request not found: " + id));
    }

    private String generateCohortId() {
        return String.format("COH-%04d", 2023 + cohortRepo.count() + 1);
    }

    public CohortRequestDto.Response toResponse(CohortRequest c) {
        List<SmeResponse> responses = responseRepo.findByCohortRequestId(c.getId());
        int confirmed = (int) responses.stream()
                .filter(r -> r.getResponseStatus() == SmeResponseStatus.ACCEPTED).count();

        List<SmeResponseDto.Response> responseDtos = responses.stream().map(r -> {
            SmeResponseDto.Response dto = new SmeResponseDto.Response();
            dto.setId(r.getId());
            dto.setSmeId(r.getSme().getId());
            dto.setSmeName(r.getSme().getFullName());
            dto.setSmeEmail(r.getSme().getEmail());
            dto.setSmeSpecialties(r.getSme().getSpecialties());
            dto.setResponseStatus(r.getResponseStatus());
            dto.setPreferredDate(r.getPreferredDate());
            dto.setDeclineReason(r.getDeclineReason());
            dto.setPingSentAt(r.getPingSentAt());
            dto.setRespondedAt(r.getRespondedAt());
            dto.setCohortId(c.getCohortId());
            return dto;
        }).collect(Collectors.toList());

        CohortRequestDto.Response dto = new CohortRequestDto.Response();
        dto.setId(c.getId());
        dto.setCohortId(c.getCohortId());
        dto.setEvaluationType(c.getEvaluationType());
        dto.setRequiredSpecialties(c.getRequiredSpecialties());
        dto.setSmesRequired(c.getSmesRequired());
        dto.setParticipantCount(c.getParticipantCount());
        dto.setPreferredDateFrom(c.getPreferredDateFrom());
        dto.setPreferredDateTo(c.getPreferredDateTo());
        dto.setSlotDuration(c.getSlotDuration());
        dto.setMode(c.getMode());
        dto.setPriority(c.getPriority());
        dto.setNotes(c.getNotes());
        dto.setAdminNote(c.getAdminNote());
        dto.setStatus(c.getStatus());
        dto.setPocName(c.getPoc().getFullName());
        dto.setPocEmail(c.getPoc().getEmail());
        dto.setPocId(c.getPoc().getId());
        dto.setProposedSmes(c.getProposedSmes().stream().map(smeService::toSummary).collect(Collectors.toList()));
        dto.setSmeResponses(responseDtos);
        dto.setConfirmedCount(confirmed);
        dto.setCreatedAt(c.getCreatedAt());
        dto.setApprovedAt(c.getApprovedAt());
        dto.setPingsSentAt(c.getPingsSentAt());
        return dto;
    }
}
