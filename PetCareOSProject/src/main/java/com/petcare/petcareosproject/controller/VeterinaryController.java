package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.model.VeterinaryTask;
import com.petcare.petcareosproject.service.VeterinaryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/veterinary")
@CrossOrigin(origins = "*")
public class VeterinaryController {
    private final VeterinaryService service;
    public VeterinaryController(VeterinaryService service) { this.service = service; }

    @PostMapping
    public VeterinaryTask checkIn(@RequestBody VeterinaryTask task) { return service.checkIn(task); }
    
    @GetMapping("/{type}")
    public List<VeterinaryTask> getActive(@PathVariable String type) { return service.getActiveTasks(type); }
    
    @PutMapping("/{id}/status")
    public VeterinaryTask updateStatus(@PathVariable Long id, @RequestParam String status) { 
        return service.updateStatus(id, status); 
    }
}