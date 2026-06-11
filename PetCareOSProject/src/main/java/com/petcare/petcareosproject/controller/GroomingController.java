package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.model.GroomingTask;
import com.petcare.petcareosproject.service.GroomingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/grooming")
@CrossOrigin(origins = "*")
public class GroomingController {
    private final GroomingService service;
    public GroomingController(GroomingService service) { this.service = service; }

    @PostMapping
    public GroomingTask addTask(@RequestBody GroomingTask task) { return service.addTask(task); }
    
    @GetMapping("/pending")
    public List<GroomingTask> getPending() { return service.getPendingTasks(); }
    
    @GetMapping("/completed")
    public List<GroomingTask> getCompleted() { return service.getCompletedTasks(); }
    
    @PutMapping("/start/{id}")
    public GroomingTask start(@PathVariable Long id) { return service.startProcessing(id); }
    
    @PutMapping("/complete/{id}")
    public GroomingTask complete(@PathVariable Long id) { return service.completeTask(id); }
}