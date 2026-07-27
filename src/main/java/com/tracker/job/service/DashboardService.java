package com.tracker.job.service;

import com.tracker.job.dto.response.DashboardStatsResponse;

/**
 * DashboardService: Dashboard analytics aur statistics calculate karne wala interface.
 */
public interface DashboardService {

    // Current student user ke saare application metrics calculate karke Dashboard DTO me return karta hai
    DashboardStatsResponse getDashboardStats(String username);
}
