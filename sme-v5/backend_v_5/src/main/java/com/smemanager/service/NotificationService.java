package com.smemanager.service;

import com.smemanager.entity.CohortRequest;
import com.smemanager.entity.Sme;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(NotificationService.class);


    @Value("${app.teams.notification.enabled:false}")
    private boolean notificationsEnabled;

    @Async
    public void sendFirstPing(Sme sme, CohortRequest cohort, String responseToken) {
        // Log the ping regardless
        log.info("First Ping ► SME: {} | Cohort: {} | Token: {} | TeamsId: {}",
                sme.getFullName(), cohort.getCohortId(), responseToken, sme.getTeamsId());

        if (!notificationsEnabled) {
            log.info("[MOCK TEAMS PING] Would send to: {} | Portal URL: http://localhost:4200/respond/{}",
                    sme.getTeamsId(), responseToken);
            return;
        }

        // Real Teams notification would go here
        // Requires Microsoft Graph API or Incoming Webhook configuration
        log.info("Teams notification enabled — implement Graph API call here");
    }
}
