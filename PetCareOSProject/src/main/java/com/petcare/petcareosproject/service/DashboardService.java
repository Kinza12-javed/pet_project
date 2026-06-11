package com.petcare.petcareosproject.service;

import com.petcare.petcareosproject.repository.*;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    private final RegistrationRepository regRepo;
    private final GroomingTaskRepository groomRepo;
    private final VeterinaryTaskRepository vetRepo;
    private final BillingTaskRepository billingRepo;
    private final DaycareTaskRepository daycareRepo;

    public DashboardService(RegistrationRepository regRepo, GroomingTaskRepository groomRepo, 
                            VeterinaryTaskRepository vetRepo, BillingTaskRepository billingRepo, 
                            DaycareTaskRepository daycareRepo) {
        this.regRepo = regRepo;
        this.groomRepo = groomRepo;
        this.vetRepo = vetRepo;
        this.billingRepo = billingRepo;
        this.daycareRepo = daycareRepo;
    }

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalActivePets", regRepo.count());
        stats.put("groomingPending", groomRepo.findByStatusOrderByArrivalTimeAsc("PENDING").size());
        stats.put("billingPending", billingRepo.findByStatusOrderByArrivalTimeAsc("PENDING").size());
        stats.put("daycareActive", daycareRepo.findByStatusNotOrderByArrivalTimeAsc("FINISHED").size());
        return stats;
    }
}