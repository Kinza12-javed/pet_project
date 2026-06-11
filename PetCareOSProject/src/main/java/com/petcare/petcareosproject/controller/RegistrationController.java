package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.model.Registration;
import com.petcare.petcareosproject.service.RegistrationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class RegistrationController {
    private final RegistrationService service;
    public RegistrationController(RegistrationService service) { this.service = service; }

    @PostMapping
    public Registration register(@RequestBody Registration reg) { return service.registerPet(reg); }
    
    @GetMapping
    public List<Registration> getAll() { return service.getAllFCFS(); }
    
    @GetMapping("/recent")
    public List<Registration> getRecent() { return service.getRecentFCFS(); }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteRegistration(id); }
}