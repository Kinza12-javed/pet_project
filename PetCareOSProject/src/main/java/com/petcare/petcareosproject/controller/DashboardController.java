package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.service.DashboardService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    private final DashboardService dashboardService;

    // Corrected Constructor (No variable mix-up)
    public DashboardController(DashboardService dashboardService) { 
        this.dashboardService = dashboardService; 
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        return dashboardService.getDashboardStats();
    }
}