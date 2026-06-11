package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.model.BillingTask;
import com.petcare.petcareosproject.model.DaycareTask;
import com.petcare.petcareosproject.service.BillingDaycareService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BillingDaycareController {
    private final BillingDaycareService service;
    public BillingDaycareController(BillingDaycareService service) { this.service = service; }

    // Billing Endpoints
    @PostMapping("/billing")
    public BillingTask addBilling(@RequestBody BillingTask task) { return service.addBillingTask(task); }
    
    @GetMapping("/billing")
    public List<BillingTask> getBillingQueue() { return service.getActiveBillingTasks(); }
    
    @PutMapping("/billing/{id}/paid")
    public BillingTask markPaid(@PathVariable Long id) { return service.markPaid(id); }
    
    @PutMapping("/billing/{id}/incomplete")
    public BillingTask markIncomplete(@PathVariable Long id, @RequestParam(required = false) Integer remainingTime) { 
        return service.markIncomplete(id, remainingTime); 
    }

    // Daycare Endpoints
    @PostMapping("/daycare")
    public DaycareTask addDaycare(@RequestBody DaycareTask task) { return service.addDaycareTask(task); }
    
    @GetMapping("/daycare")
    public List<DaycareTask> getDaycareQueue() { return service.getActiveDaycareTasks(); }
    
    @PutMapping("/daycare/{id}/start")
    public DaycareTask startPlay(@PathVariable Long id) { return service.startPlay(id); }
    
    @PutMapping("/daycare/{id}/finish")
    public DaycareTask finishPlay(@PathVariable Long id) { return service.finishPlay(id); }
    
    @PutMapping("/daycare/{id}/more")
    public DaycareTask requestMoreTime(@PathVariable Long id, @RequestParam(required = false) Integer remainingTime) { 
        return service.requestMoreTime(id, remainingTime); 
    }
}