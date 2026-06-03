package com.smemanager.dto;

import com.smemanager.enums.SmeResponseStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SmeResponseDto {

    public static class RespondRequest {
        private String token, decision, declineReason;
        private LocalDate preferredDate;
        public RespondRequest() {}
        public String    getToken()         { return token; }
        public String    getDecision()      { return decision; }
        public LocalDate getPreferredDate() { return preferredDate; }
        public String    getDeclineReason() { return declineReason; }
        public void setToken(String v)            { token         = v; }
        public void setDecision(String v)         { decision      = v; }
        public void setPreferredDate(LocalDate v) { preferredDate = v; }
        public void setDeclineReason(String v)    { declineReason = v; }
    }

    public static class Response {
        private Long id, smeId;
        private String smeName, smeEmail, cohortId, declineReason;
        private List<String>      smeSpecialties;
        private SmeResponseStatus responseStatus;
        private LocalDate         preferredDate;
        private LocalDateTime     pingSentAt, respondedAt, tokenExpiresAt;
        public Response() {}
        public Long               getId()             { return id; }
        public Long               getSmeId()          { return smeId; }
        public String             getSmeName()        { return smeName; }
        public String             getSmeEmail()       { return smeEmail; }
        public List<String>       getSmeSpecialties() { return smeSpecialties; }
        public SmeResponseStatus  getResponseStatus() { return responseStatus; }
        public LocalDate          getPreferredDate()  { return preferredDate; }
        public String             getDeclineReason()  { return declineReason; }
        public LocalDateTime      getPingSentAt()     { return pingSentAt; }
        public LocalDateTime      getRespondedAt()    { return respondedAt; }
        public String             getCohortId()       { return cohortId; }
        public LocalDateTime      getTokenExpiresAt() { return tokenExpiresAt; }
        public void setId(Long v)                          { id             = v; }
        public void setSmeId(Long v)                       { smeId          = v; }
        public void setSmeName(String v)                   { smeName        = v; }
        public void setSmeEmail(String v)                  { smeEmail       = v; }
        public void setSmeSpecialties(List<String> v)      { smeSpecialties = v; }
        public void setResponseStatus(SmeResponseStatus v) { responseStatus = v; }
        public void setPreferredDate(LocalDate v)          { preferredDate  = v; }
        public void setDeclineReason(String v)             { declineReason  = v; }
        public void setPingSentAt(LocalDateTime v)         { pingSentAt     = v; }
        public void setRespondedAt(LocalDateTime v)        { respondedAt    = v; }
        public void setCohortId(String v)                  { cohortId       = v; }
        public void setTokenExpiresAt(LocalDateTime v)     { tokenExpiresAt = v; }
    }
}
