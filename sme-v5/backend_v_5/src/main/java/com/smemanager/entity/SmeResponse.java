package com.smemanager.entity;

import com.smemanager.enums.SmeResponseStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "sme_responses")
public class SmeResponse {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cohort_request_id", nullable = false)
    private CohortRequest cohortRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sme_id", nullable = false)
    private Sme sme;

    @Enumerated(EnumType.STRING)
    private SmeResponseStatus responseStatus = SmeResponseStatus.PENDING;

    private LocalDate preferredDate;
    @Column(columnDefinition = "TEXT") private String declineReason;
    private String        responseToken;
    private LocalDateTime pingSentAt;
    private LocalDateTime respondedAt;
    private LocalDateTime tokenExpiresAt;
    @Column(updatable = false) private LocalDateTime createdAt;

    public SmeResponse() {}

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); }

    public Long              getId()             { return id; }
    public CohortRequest     getCohortRequest()  { return cohortRequest; }
    public Sme               getSme()            { return sme; }
    public SmeResponseStatus getResponseStatus() { return responseStatus; }
    public LocalDate         getPreferredDate()  { return preferredDate; }
    public String            getDeclineReason()  { return declineReason; }
    public String            getResponseToken()  { return responseToken; }
    public LocalDateTime     getPingSentAt()     { return pingSentAt; }
    public LocalDateTime     getRespondedAt()    { return respondedAt; }
    public LocalDateTime     getTokenExpiresAt() { return tokenExpiresAt; }
    public LocalDateTime     getCreatedAt()      { return createdAt; }

    public void setId(Long v)                             { id = v; }
    public void setCohortRequest(CohortRequest v)         { cohortRequest = v; }
    public void setSme(Sme v)                             { sme = v; }
    public void setResponseStatus(SmeResponseStatus v)    { responseStatus = v; }
    public void setPreferredDate(LocalDate v)             { preferredDate = v; }
    public void setDeclineReason(String v)                { declineReason = v; }
    public void setResponseToken(String v)                { responseToken = v; }
    public void setPingSentAt(LocalDateTime v)            { pingSentAt = v; }
    public void setRespondedAt(LocalDateTime v)           { respondedAt = v; }
    public void setTokenExpiresAt(LocalDateTime v)        { tokenExpiresAt = v; }
    public void setCreatedAt(LocalDateTime v)             { createdAt = v; }
}
