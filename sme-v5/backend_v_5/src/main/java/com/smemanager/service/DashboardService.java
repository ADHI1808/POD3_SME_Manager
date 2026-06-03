package com.smemanager.service;

import com.smemanager.dto.CohortRequestDto;
import com.smemanager.dto.DashboardStatsDto;
import com.smemanager.enums.AvailabilityStatus;
import com.smemanager.enums.RequestStatus;
import com.smemanager.repository.CohortRequestRepository;
import com.smemanager.repository.SmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    @Autowired private SmeRepository           smeRepo;
    @Autowired private CohortRequestRepository cohortRepo;
    @Autowired private ActivityLogService      logService;
    @Autowired private CohortRequestService    cohortService;

    public DashboardStatsDto getAdminStats() {
        List<CohortRequestDto.Response> pending = cohortRepo
                .findByStatus(RequestStatus.SUBMITTED)
                .stream().map(cohortService::toResponse).collect(Collectors.toList());

        DashboardStatsDto dto = new DashboardStatsDto();
        dto.setTotalSmes(smeRepo.count());
        dto.setAvailableSmes(smeRepo.countByAvailabilityStatus(AvailabilityStatus.AVAILABLE));
        dto.setBookedSmes(smeRepo.countByAvailabilityStatus(AvailabilityStatus.BOOKED));
        dto.setPendingSmes(smeRepo.countByAvailabilityStatus(AvailabilityStatus.PENDING));
        dto.setPendingApprovals((long) pending.size());
        dto.setBookedThisMonth(smeRepo.countByAvailabilityStatus(AvailabilityStatus.BOOKED));
        dto.setRecentActivity(logService.getRecentActivity(10));
        dto.setRecentRequests(pending);
        return dto;
    }

    public DashboardStatsDto getPocStats(String pocEmail) {
        List<CohortRequestDto.Response> all = cohortService.getRequestsByPoc(pocEmail);

        long confirmed     = all.stream().filter(r -> r.getStatus() == RequestStatus.CONFIRMED).count();
        long pending       = all.stream().filter(r -> r.getStatus() == RequestStatus.SUBMITTED).count();
        long declined      = all.stream().filter(r -> r.getStatus() == RequestStatus.REJECTED).count();
        long active        = all.stream().filter(r -> r.getStatus() == RequestStatus.APPROVED
                                                   || r.getStatus() == RequestStatus.CONFIRMED).count();
        long smeConfirmed  = all.stream()
                .mapToLong(r -> r.getConfirmedCount() != null ? r.getConfirmedCount() : 0).sum();

        DashboardStatsDto dto = new DashboardStatsDto();
        dto.setActiveCohorts(active);
        dto.setSmeConfirmed(smeConfirmed);
        dto.setAwaitingApproval(pending);
        dto.setDeclined(declined);
        dto.setRecentActivity(logService.getRecentActivity(6));
        return dto;
    }
}
