package com.smemanager.entity;

import com.smemanager.enums.AvailabilityStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "smes")
public class Sme {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)                private String            fullName;
    @Column(nullable = false, unique = true) private String            email;
    @Column(nullable = false)                private String            department;
    private String designation;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "sme_specialties", joinColumns = @JoinColumn(name = "sme_id"))
    @Column(name = "specialty")
    private List<String> specialties = new ArrayList<>();

    private Integer yearsOfExperience;
    private String  phone;
    @Column(name = "teams_id") private String teamsId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AvailabilityStatus availabilityStatus = AvailabilityStatus.AVAILABLE;

    @Column(columnDefinition = "TEXT") private String bio;
    private LocalDate     lastBooked;
    @Column(updatable = false) private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Sme() {}

    @PrePersist void onCreate() { createdAt = LocalDateTime.now(); updatedAt = LocalDateTime.now(); }
    @PreUpdate  void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long               getId()                 { return id; }
    public String             getFullName()           { return fullName; }
    public String             getEmail()              { return email; }
    public String             getDepartment()         { return department; }
    public String             getDesignation()        { return designation; }
    public List<String>       getSpecialties()        { return specialties; }
    public Integer            getYearsOfExperience()  { return yearsOfExperience; }
    public String             getPhone()              { return phone; }
    public String             getTeamsId()            { return teamsId; }
    public AvailabilityStatus getAvailabilityStatus() { return availabilityStatus; }
    public String             getBio()                { return bio; }
    public LocalDate          getLastBooked()         { return lastBooked; }
    public LocalDateTime      getCreatedAt()          { return createdAt; }
    public LocalDateTime      getUpdatedAt()          { return updatedAt; }

    public void setId(Long v)                               { id = v; }
    public void setFullName(String v)                       { fullName = v; }
    public void setEmail(String v)                          { email = v; }
    public void setDepartment(String v)                     { department = v; }
    public void setDesignation(String v)                    { designation = v; }
    public void setSpecialties(List<String> v)              { specialties = v; }
    public void setYearsOfExperience(Integer v)             { yearsOfExperience = v; }
    public void setPhone(String v)                          { phone = v; }
    public void setTeamsId(String v)                        { teamsId = v; }
    public void setAvailabilityStatus(AvailabilityStatus v) { availabilityStatus = v; }
    public void setBio(String v)                            { bio = v; }
    public void setLastBooked(LocalDate v)                  { lastBooked = v; }
    public void setCreatedAt(LocalDateTime v)               { createdAt = v; }
    public void setUpdatedAt(LocalDateTime v)               { updatedAt = v; }
}
