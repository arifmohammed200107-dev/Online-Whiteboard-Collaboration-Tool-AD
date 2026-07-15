package com.examly.springapp.controller;

import com.examly.springapp.dto.AnalyticsDTO;
import com.examly.springapp.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/analytics")
@SecurityRequirement(name = "Bearer Authentication")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/workspace/{workspaceId}")
    public ResponseEntity<AnalyticsDTO> getWorkspaceAnalytics(@PathVariable("workspaceId") Long workspaceId) {
        AnalyticsDTO analytics = analyticsService.getWorkspaceAnalytics(workspaceId);
        return ResponseEntity.ok(analytics);
    }
}
