package com.smemanager.dto;

import java.util.List;

public class DashboardStatsDto {
    private Long totalSmes, availableSmes, bookedSmes, pendingSmes, pendingApprovals, bookedThisMonth;
    private Long activeCohorts, smeConfirmed, awaitingApproval, declined;
    private List<ActivityLogDto>            recentActivity;
    private List<CohortRequestDto.Response> recentRequests;

    public DashboardStatsDto() {}

    public Long getTotalSmes()        { return totalSmes; }
    public Long getAvailableSmes()    { return availableSmes; }
    public Long getBookedSmes()       { return bookedSmes; }
    public Long getPendingSmes()      { return pendingSmes; }
    public Long getPendingApprovals() { return pendingApprovals; }
    public Long getBookedThisMonth()  { return bookedThisMonth; }
    public Long getActiveCohorts()    { return activeCohorts; }
    public Long getSmeConfirmed()     { return smeConfirmed; }
    public Long getAwaitingApproval() { return awaitingApproval; }
    public Long getDeclined()         { return declined; }
    public List<ActivityLogDto>            getRecentActivity() { return recentActivity; }
    public List<CohortRequestDto.Response> getRecentRequests() { return recentRequests; }

    public void setTotalSmes(Long v)        { totalSmes        = v; }
    public void setAvailableSmes(Long v)    { availableSmes    = v; }
    public void setBookedSmes(Long v)       { bookedSmes       = v; }
    public void setPendingSmes(Long v)      { pendingSmes      = v; }
    public void setPendingApprovals(Long v) { pendingApprovals = v; }
    public void setBookedThisMonth(Long v)  { bookedThisMonth  = v; }
    public void setActiveCohorts(Long v)    { activeCohorts    = v; }
    public void setSmeConfirmed(Long v)     { smeConfirmed     = v; }
    public void setAwaitingApproval(Long v) { awaitingApproval = v; }
    public void setDeclined(Long v)         { declined         = v; }
    public void setRecentActivity(List<ActivityLogDto> v)            { recentActivity = v; }
    public void setRecentRequests(List<CohortRequestDto.Response> v) { recentRequests = v; }
}
