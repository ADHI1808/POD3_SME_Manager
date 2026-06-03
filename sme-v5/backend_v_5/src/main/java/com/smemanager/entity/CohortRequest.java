package com.smemanager.entity;

import com.smemanager.enums.RequestStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cohort_requests")
public class CohortRequest {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) private String cohortId;
    @Column(nullable = false)                private String evaluationType;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "cohort_specialties", joinColumns = @JoinColumn(name = "cohort_request_id"))
    @Column(name = "specialty")
    private List<String> requiredSpecialties = new ArrayList<>();

    @Column(nullable = false) private Integer smesRequired;
    private Integer   participantCount;
    private LocalDate preferredDateFrom;
    private LocalDate preferredDateTo;
    private String    slotDuration;
    private String    mode;
    @Column(nullable = false) private String priority = "MEDIUM";
    @Column(columnDefinition = "TEXT") private String notes;
    @Column(columnDefinition = "TEXT") private String adminNote;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.SUBMITTED;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poc_id", nullable = false)
    private User poc;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "cohort_proposed_smes",
               joinColumns = @JoinColumn(name = "cohort_request_id"),
               inverseJoinColumns = @JoinColumn(name = "sme_id"))
    private List<Sme> proposedSmes = new ArrayList<>();

    @OneToMany(mappedBy = "cohortRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SmeResponse> smeResponses = new ArrayList<>();

    @Column(updatable = false) private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime pingsSentAt;

    public CohortRequest() {}

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate  void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long              getId()                  { return id; }
    public String            getCohortId()            { return cohortId; }
    public String            getEvaluationType()      { return evaluationType; }
    public List<String>      getRequiredSpecialties() { return requiredSpecialties; }
    public Integer           getSmesRequired()        { return smesRequired; }
    public Integer           getParticipantCount()    { return participantCount; }
    public LocalDate         getPreferredDateFrom()   { return preferredDateFrom; }
    public LocalDate         getPreferredDateTo()     { return preferredDateTo; }
    public String            getSlotDuration()        { return slotDuration; }
    public String            getMode()                { return mode; }
    public String            getPriority()            { return priority; }
    public String            getNotes()               { return notes; }
    public String            getAdminNote()           { return adminNote; }
    public RequestStatus     getStatus()              { return status; }
    public User              getPoc()                 { return poc; }
    public List<Sme>         getProposedSmes()        { return proposedSmes; }
    public List<SmeResponse> getSmeResponses()        { return smeResponses; }
    public LocalDateTime     getCreatedAt()           { return createdAt; }
    public LocalDateTime     getUpdatedAt()           { return updatedAt; }
    public LocalDateTime     getApprovedAt()          { return approvedAt; }
    public LocalDateTime     getPingsSentAt()         { return pingsSentAt; }

    public void setId(Long v)                              { id = v; }
    public void setCohortId(String v)                      { cohortId = v; }
    public void setEvaluationType(String v)                { evaluationType = v; }
    public void setRequiredSpecialties(List<String> v)     { requiredSpecialties = v; }
    public void setSmesRequired(Integer v)                 { smesRequired = v; }
    public void setParticipantCount(Integer v)             { participantCount = v; }
    public void setPreferredDateFrom(LocalDate v)          { preferredDateFrom = v; }
    public void setPreferredDateTo(LocalDate v)            { preferredDateTo = v; }
    public void setSlotDuration(String v)                  { slotDuration = v; }
    public void setMode(String v)                          { mode = v; }
    public void setPriority(String v)                      { priority = v; }
    public void setNotes(String v)                         { notes = v; }
    public void setAdminNote(String v)                     { adminNote = v; }
    public void setStatus(RequestStatus v)                 { status = v; }
    public void setPoc(User v)                             { poc = v; }
    public void setProposedSmes(List<Sme> v)               { proposedSmes = v; }
    public void setSmeResponses(List<SmeResponse> v)       { smeResponses = v; }
    public void setCreatedAt(LocalDateTime v)              { createdAt = v; }
    public void setUpdatedAt(LocalDateTime v)              { updatedAt = v; }
    public void setApprovedAt(LocalDateTime v)             { approvedAt = v; }
    public void setPingsSentAt(LocalDateTime v)            { pingsSentAt = v; }
}
