package com.example.FinanTrack.controller;

import com.example.FinanTrack.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public Map<String, BigDecimal> getSummary() {
        return dashboardService.getSummary();
    }
}
