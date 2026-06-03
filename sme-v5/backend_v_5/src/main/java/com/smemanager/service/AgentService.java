package com.smemanager.service;

import com.smemanager.dto.AgentDto;
import com.smemanager.dto.CohortRequestDto;
import com.smemanager.dto.SmeDto;
import com.smemanager.entity.Sme;
import com.smemanager.enums.AvailabilityStatus;
import com.smemanager.repository.SmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class AgentService {

    @Autowired private SmeRepository        smeRepo;
    @Autowired private CohortRequestService cohortService;

    public AgentDto.Analysis analyse(Long requestId) {
        CohortRequestDto.Response req = cohortService.getRequestById(requestId);

        List<String> specialties = req.getRequiredSpecialties();
        int          smesNeeded  = req.getSmesRequired() != null ? req.getSmesRequired() : 1;
        String       priority    = req.getPriority() != null ? req.getPriority() : "MEDIUM";
        LocalDate    dateFrom    = req.getPreferredDateFrom();
        LocalDate    dateTo      = req.getPreferredDateTo();

        List<Sme> allSmes    = smeRepo.findAll();
        List<Sme> matching   = new ArrayList<>();
        List<Sme> available  = new ArrayList<>();
        List<Sme> conflicted = new ArrayList<>();

        for (Sme sme : allSmes) {
            boolean matchesSpec = false;
            for (String spec : specialties)
                for (String sp : sme.getSpecialties())
                    if (sp.equalsIgnoreCase(spec.trim())) { matchesSpec = true; break; }
            if (!matchesSpec) continue;
            matching.add(sme);
            if (sme.getAvailabilityStatus() == AvailabilityStatus.AVAILABLE)
                available.add(sme);
            else if (sme.getAvailabilityStatus() == AvailabilityStatus.BOOKED
                  || sme.getAvailabilityStatus() == AvailabilityStatus.PENDING)
                conflicted.add(sme);
        }

        long    daysUntilStart = dateFrom != null ? ChronoUnit.DAYS.between(LocalDate.now(), dateFrom) : 30;
        long    windowDays     = (dateFrom != null && dateTo != null) ? ChronoUnit.DAYS.between(dateFrom, dateTo) + 1 : 7;
        boolean tightDeadline  = daysUntilStart < 5;
        boolean veryTight      = daysUntilStart < 2;
        boolean shortWindow    = windowDays < 3;

        List<SmeDto.Summary> proposed = req.getProposedSmes();
        long proposedAvailable  = proposed.stream().filter(s -> s.getAvailabilityStatus() == AvailabilityStatus.AVAILABLE).count();
        long proposedBooked     = proposed.stream().filter(s -> s.getAvailabilityStatus() == AvailabilityStatus.BOOKED || s.getAvailabilityStatus() == AvailabilityStatus.PENDING).count();
        boolean enoughProposed  = proposedAvailable >= smesNeeded;
        boolean allBooked       = !proposed.isEmpty() && proposedBooked == proposed.size();

        int score = 100;
        List<String> positives = new ArrayList<>();
        List<String> warnings  = new ArrayList<>();
        List<String> actions   = new ArrayList<>();

        if (available.size() >= smesNeeded * 2)
            positives.add(available.size() + " matching SMEs available — strong pool for " + smesNeeded + " needed");
        else if (available.size() >= smesNeeded) {
            positives.add("Just enough available SMEs (" + available.size() + " available, " + smesNeeded + " needed)");
            score -= 10;
        } else if (available.size() > 0) {
            warnings.add("Only " + available.size() + " available but " + smesNeeded + " needed — pool is thin");
            score -= 30;
        } else {
            warnings.add("No available SMEs match the requested specialties: " + String.join(", ", specialties));
            score -= 60;
        }

        if (enoughProposed)
            positives.add("POC selected " + proposedAvailable + " available SME(s) — no conflicts in selection");
        else if (allBooked) {
            warnings.add("All " + proposed.size() + " proposed SMEs are currently booked — selection needs revision");
            score -= 35; actions.add("Replace booked SMEs with available alternatives before approving");
        } else if (proposedBooked > 0) {
            warnings.add(proposedBooked + " of " + proposed.size() + " proposed SME(s) are booked — potential conflicts");
            score -= 15; actions.add("Deselect booked SME(s) or verify their schedule before approving");
        }

        if (matching.isEmpty()) {
            warnings.add("No SMEs in the database have the required specialties: " + String.join(", ", specialties));
            score -= 40; actions.add("Add SMEs with " + String.join(", ", specialties) + " expertise to the database first");
        } else
            positives.add("Specialties " + String.join(", ", specialties) + " covered by " + matching.size() + " SME(s) in the pool");

        if (veryTight) {
            warnings.add("Start date is in " + daysUntilStart + " day(s) — extremely tight for Teams ping responses");
            score -= 25; actions.add("Contact SMEs directly via Teams before formally approving");
        } else if (tightDeadline) {
            warnings.add("Start date is in " + daysUntilStart + " day(s) — limited time for SME responses");
            score -= 10; actions.add("Approve promptly so SMEs have maximum time to respond");
        } else
            positives.add("Start date is " + daysUntilStart + " day(s) away — sufficient response window");

        if (shortWindow) { warnings.add("Evaluation window is only " + windowDays + " day(s) — limited scheduling flexibility"); score -= 10; }
        if ("HIGH".equalsIgnoreCase(priority)) positives.add("HIGH priority request — escalate review if needed");
        if (!conflicted.isEmpty() && conflicted.size() >= available.size()) {
            warnings.add("High SME booking pressure — " + conflicted.size() + " of " + matching.size() + " matching SMEs already engaged");
            score -= 10;
        }

        score = Math.max(0, Math.min(100, score));

        String recommendation, headline, urgency;
        if (score >= 75 && warnings.isEmpty()) {
            recommendation = "APPROVE"; headline = "✅ Approve — pool is healthy and selection is conflict-free"; urgency = "LOW";
        } else if (score >= 75) {
            recommendation = "APPROVE"; headline = "✅ Approve with minor notes — " + warnings.size() + " item(s) to watch"; urgency = tightDeadline ? "HIGH" : "MEDIUM";
        } else if (score >= 45) {
            recommendation = "FLAG"; headline = "⚠️ Review before approving — " + warnings.size() + " concern(s) identified"; urgency = "HIGH";
        } else {
            recommendation = "REJECT_RISK"; headline = "🚨 High risk — approval not recommended without changes"; urgency = "HIGH";
        }

        if (actions.isEmpty()) actions.add("Review proposed SMEs, confirm selection, then click Approve & Notify");

        List<Long> proposedIds = proposed.stream().map(SmeDto.Summary::getId).collect(Collectors.toList());
        List<String> recommended = available.stream()
                .filter(s -> !proposedIds.contains(s.getId())).limit(3)
                .map(s -> s.getFullName() + " (" + String.join("/", s.getSpecialties().subList(0, Math.min(2, s.getSpecialties().size()))) + ", " + s.getYearsOfExperience() + " yrs)")
                .collect(Collectors.toList());
        if (!recommended.isEmpty()) actions.add("Alternative available SMEs: " + String.join(" | ", recommended));

        AgentDto.SmeAvailabilitySummary pool = new AgentDto.SmeAvailabilitySummary();
        pool.setTotalAvailable((int) smeRepo.countByAvailabilityStatus(AvailabilityStatus.AVAILABLE));
        pool.setTotalBooked((int) smeRepo.countByAvailabilityStatus(AvailabilityStatus.BOOKED));
        pool.setTotalPending((int) smeRepo.countByAvailabilityStatus(AvailabilityStatus.PENDING));
        pool.setMatchingSpecialty(matching.size());
        pool.setMatchingAndAvailable(available.size());
        pool.setRecommendedSmeNames(recommended);
        pool.setConflictSmeNames(conflicted.stream().map(Sme::getFullName).collect(Collectors.toList()));

        AgentDto.Analysis analysis = new AgentDto.Analysis();
        analysis.setRecommendation(recommendation);
        analysis.setHeadline(headline);
        analysis.setExplanation(buildExplanation(req, available.size(), matching.size(), smesNeeded, daysUntilStart, proposedBooked, score, priority));
        analysis.setUrgency(urgency);
        analysis.setPositives(positives);
        analysis.setWarnings(warnings);
        analysis.setActions(actions);
        analysis.setSmePool(pool);
        analysis.setConfidenceScore(score);
        return analysis;
    }

    private String buildExplanation(CohortRequestDto.Response req, int available, int matching,
                                     int needed, long daysUntil, long booked, int score, String priority) {
        StringBuilder sb = new StringBuilder();
        sb.append("This ").append(req.getEvaluationType()).append(" request from ").append(req.getPocName());
        sb.append(" requires ").append(needed).append(" SME(s) in ").append(String.join(", ", req.getRequiredSpecialties())).append(". ");
        sb.append("The SME pool has ").append(matching).append(" expert(s) matching these specialties, of whom ").append(available).append(" are currently available. ");
        sb.append(available >= needed ? "This meets the requirement. " : "This falls short of the " + needed + " needed. ");
        if (booked > 0) sb.append(booked).append(" of the proposed SME(s) are already booked, creating scheduling risk. ");
        sb.append("The evaluation is scheduled to start in ").append(daysUntil).append(" day(s)");
        sb.append(daysUntil < 5 ? " — this is a tight timeline requiring immediate action. " : ", leaving adequate time for SME responses. ");
        sb.append("Overall confidence score: ").append(score).append("/100 (").append(priority).append(" priority).");
        return sb.toString();
    }
}
