package com.smemanager.dto;

import java.time.LocalDateTime;

public class ActivityLogDto {
    private Long          id;
    private String        activityType;
    private String        description;
    private String        performedBy;
    private String        targetEntity;
    private LocalDateTime createdAt;

    public ActivityLogDto() {}

    public Long          getId()           { return id; }
    public String        getActivityType() { return activityType; }
    public String        getDescription()  { return description; }
    public String        getPerformedBy()  { return performedBy; }
    public String        getTargetEntity() { return targetEntity; }
    public LocalDateTime getCreatedAt()    { return createdAt; }

    public void setId(Long v)                  { id = v; }
    public void setActivityType(String v)      { activityType = v; }
    public void setDescription(String v)       { description = v; }
    public void setPerformedBy(String v)       { performedBy = v; }
    public void setTargetEntity(String v)      { targetEntity = v; }
    public void setCreatedAt(LocalDateTime v)  { createdAt = v; }
}
