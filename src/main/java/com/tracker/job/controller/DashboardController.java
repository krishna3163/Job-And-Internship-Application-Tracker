package com.tracker.job.controller;

import com.tracker.job.dto.response.ApiResponse;
import com.tracker.job.dto.response.DashboardStatsResponse;
import com.tracker.job.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * DashboardController: Student dashboard analytics REST endpoint.
 */
@RestController
@RequestMapping("/api/v1/dashboard")
@Tag(name = "3. Dashboard Analytics", description = "Application statistics, status metrics, and upcoming deadlines summary APIs")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    @Operation(summary = "Get Dashboard Summary & Analytics", description = "Total applications, status counts, response rate %, selection rate %, upcoming deadlines aur recent applications get karein")
    public ResponseEntity<ApiResponse<DashboardStatsResponse>> getDashboardStats(Authentication authentication) {
        DashboardStatsResponse stats = dashboardService.getDashboardStats(authentication.getName());
        return ResponseEntity.ok(ApiResponse.success("Dashboard metrics fetched successfully!", stats));
    }
}
