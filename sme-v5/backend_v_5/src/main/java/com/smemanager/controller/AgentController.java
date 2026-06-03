package com.smemanager.controller;

import com.smemanager.dto.AgentDto;
import com.smemanager.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/agent")
public class AgentController {

    @Autowired private AgentService agentService;

    /**
     * GET /admin/agent/analyse/{requestId}
     * Returns the AI Decision Assistant analysis for a specific cohort request.
     * Only ADMIN role can access (secured by /admin/** in SecurityConfig).
     */
    @GetMapping("/analyse/{requestId}")
    public ResponseEntity<AgentDto.Analysis> analyse(@PathVariable Long requestId) {
        return ResponseEntity.ok(agentService.analyse(requestId));
    }
}
