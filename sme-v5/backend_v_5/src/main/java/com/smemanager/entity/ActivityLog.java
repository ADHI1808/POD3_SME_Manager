package com.smemanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/**
 * ActivityLog — plain Java entity with getters, setters and @Autowired injection
 * without the Lombok plugin installed.
 */
@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String activityType;

    @Column(nullable = false)
    private String description;

    private String performedBy;
    private String targetEntity;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    // Required by JPA
    public ActivityLog() {}

    // Used by ActivityLogService.log(...)
    public ActivityLog(String activityType, String description,
                       String performedBy, String targetEntity) {
        this.activityType = activityType;
        this.description  = description;
        this.performedBy  = performedBy;
        this.targetEntity = targetEntity;
    }

    @PrePersist
    void onCreate() { this.createdAt = LocalDateTime.now(); }

    // Getters
    public Long            getId()            { return id; }
    public String          getActivityType()  { return activityType; }
    public String          getDescription()   { return description; }
    public String          getPerformedBy()   { return performedBy; }
    public String          getTargetEntity()  { return targetEntity; }
    public LocalDateTime   getCreatedAt()     { return createdAt; }

    // Setters
    public void setId(Long id)                         { this.id = id; }
    public void setActivityType(String activityType)   { this.activityType = activityType; }
    public void setDescription(String description)     { this.description = description; }
    public void setPerformedBy(String performedBy)     { this.performedBy = performedBy; }
    public void setTargetEntity(String targetEntity)   { this.targetEntity = targetEntity; }
    public void setCreatedAt(LocalDateTime createdAt)  { this.createdAt = createdAt; }
}
