package com.smemanager.service;

import com.smemanager.dto.ActivityLogDto;
import com.smemanager.entity.ActivityLog;
import com.smemanager.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityLogService {

    @Autowired private ActivityLogRepository repo;

    public void log(String type, String description, String performedBy, String targetEntity) {
        repo.save(new ActivityLog(type, description, performedBy, targetEntity));
    }

    public List<ActivityLogDto> getRecentActivity(int limit) {
        return repo.findAllByOrderByCreatedAtDesc(PageRequest.of(0, limit))
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private ActivityLogDto toDto(ActivityLog a) {
        ActivityLogDto dto = new ActivityLogDto();
        dto.setId(a.getId());
        dto.setActivityType(a.getActivityType());
        dto.setDescription(a.getDescription());
        dto.setPerformedBy(a.getPerformedBy());
        dto.setTargetEntity(a.getTargetEntity());
        dto.setCreatedAt(a.getCreatedAt());
        return dto;
    }
}
