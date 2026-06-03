package com.smemanager.dto;

import com.smemanager.enums.RequestStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CohortRequestDto {

    public static class CreateRequest {
        private String evaluationType, slotDuration, mode, priority, notes;
        private List<String> requiredSpecialties;
        private Integer smesRequired, participantCount;
        private LocalDate preferredDateFrom, preferredDateTo;
        private List<Long> proposedSmeIds;
        public CreateRequest() {}
        public String       getEvaluationType()      { return evaluationType; }
        public List<String> getRequiredSpecialties()  { return requiredSpecialties; }
        public Integer      getSmesRequired()         { return smesRequired; }
        public Integer      getParticipantCount()     { return participantCount; }
        public LocalDate    getPreferredDateFrom()    { return preferredDateFrom; }
        public LocalDate    getPreferredDateTo()      { return preferredDateTo; }
        public String       getSlotDuration()         { return slotDuration; }
        public String       getMode()                 { return mode; }
        public String       getPriority()             { return priority; }
        public String       getNotes()                { return notes; }
        public List<Long>   getProposedSmeIds()       { return proposedSmeIds; }
        public void setEvaluationType(String v)            { evaluationType     = v; }
        public void setRequiredSpecialties(List<String> v) { requiredSpecialties= v; }
        public void setSmesRequired(Integer v)             { smesRequired       = v; }
        public void setParticipantCount(Integer v)         { participantCount   = v; }
        public void setPreferredDateFrom(LocalDate v)      { preferredDateFrom  = v; }
        public void setPreferredDateTo(LocalDate v)        { preferredDateTo    = v; }
        public void setSlotDuration(String v)              { slotDuration       = v; }
        public void setMode(String v)                      { mode               = v; }
        public void setPriority(String v)                  { priority           = v; }
        public void setNotes(String v)                     { notes              = v; }
        public void setProposedSmeIds(List<Long> v)        { proposedSmeIds     = v; }
    }

    public static class Response {
        private Long id;
        private String cohortId, evaluationType, slotDuration, mode, priority;
        private String notes, adminNote, pocName, pocEmail;
        private List<String> requiredSpecialties;
        private Integer smesRequired, participantCount, confirmedCount;
        private LocalDate preferredDateFrom, preferredDateTo;
        private RequestStatus status;
        private Long pocId;
        private List<SmeDto.Summary> proposedSmes;
        private List<SmeResponseDto.Response> smeResponses;
        private LocalDateTime createdAt, approvedAt, pingsSentAt;
        public Response() {}

        public Long           getId()                  { return id; }
        public String         getCohortId()            { return cohortId; }
        public String         getEvaluationType()      { return evaluationType; }
        public List<String>   getRequiredSpecialties() { return requiredSpecialties; }
        public Integer        getSmesRequired()        { return smesRequired; }
        public Integer        getParticipantCount()    { return participantCount; }
        public LocalDate      getPreferredDateFrom()   { return preferredDateFrom; }
        public LocalDate      getPreferredDateTo()     { return preferredDateTo; }
        public String         getSlotDuration()        { return slotDuration; }
        public String         getMode()                { return mode; }
        public String         getPriority()            { return priority; }
        public String         getNotes()               { return notes; }
        public String         getAdminNote()           { return adminNote; }
        public RequestStatus  getStatus()              { return status; }
        public String         getPocName()             { return pocName; }
        public String         getPocEmail()            { return pocEmail; }
        public Long           getPocId()               { return pocId; }
        public List<SmeDto.Summary>          getProposedSmes()  { return proposedSmes; }
        public List<SmeResponseDto.Response> getSmeResponses()  { return smeResponses; }
        public Integer        getConfirmedCount()      { return confirmedCount; }
        public LocalDateTime  getCreatedAt()           { return createdAt; }
        public LocalDateTime  getApprovedAt()          { return approvedAt; }
        public LocalDateTime  getPingsSentAt()         { return pingsSentAt; }

        public void setId(Long v)                                    { id                = v; }
        public void setCohortId(String v)                            { cohortId          = v; }
        public void setEvaluationType(String v)                      { evaluationType    = v; }
        public void setRequiredSpecialties(List<String> v)           { requiredSpecialties=v; }
        public void setSmesRequired(Integer v)                       { smesRequired      = v; }
        public void setParticipantCount(Integer v)                   { participantCount  = v; }
        public void setPreferredDateFrom(LocalDate v)                { preferredDateFrom = v; }
        public void setPreferredDateTo(LocalDate v)                  { preferredDateTo   = v; }
        public void setSlotDuration(String v)                        { slotDuration      = v; }
        public void setMode(String v)                                { mode              = v; }
        public void setPriority(String v)                            { priority          = v; }
        public void setNotes(String v)                               { notes             = v; }
        public void setAdminNote(String v)                           { adminNote         = v; }
        public void setStatus(RequestStatus v)                       { status            = v; }
        public void setPocName(String v)                             { pocName           = v; }
        public void setPocEmail(String v)                            { pocEmail          = v; }
        public void setPocId(Long v)                                 { pocId             = v; }
        public void setProposedSmes(List<SmeDto.Summary> v)         { proposedSmes      = v; }
        public void setSmeResponses(List<SmeResponseDto.Response> v) { smeResponses      = v; }
        public void setConfirmedCount(Integer v)                     { confirmedCount    = v; }
        public void setCreatedAt(LocalDateTime v)                    { createdAt         = v; }
        public void setApprovedAt(LocalDateTime v)                   { approvedAt        = v; }
        public void setPingsSentAt(LocalDateTime v)                  { pingsSentAt       = v; }
    }

    public static class ApprovalDecision {
        private String decision, adminNote;
        private List<Long> selectedSmeIds;
        public ApprovalDecision() {}
        public String    getDecision()         { return decision; }
        public String    getAdminNote()        { return adminNote; }
        public List<Long> getSelectedSmeIds()  { return selectedSmeIds; }
        public void setDecision(String v)          { decision      = v; }
        public void setAdminNote(String v)         { adminNote     = v; }
        public void setSelectedSmeIds(List<Long> v){ selectedSmeIds= v; }
    }
}
