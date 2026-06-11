package com.petcare.petcareosproject.controller;

import com.petcare.petcareosproject.model.Registration;
import com.petcare.petcareosproject.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ViewController {

    private final RegistrationService registrationService;

    public ViewController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/")
    public String index(Model model) {
        return "redirect:/registration";
    }

    @GetMapping("/registration")
    public String registration(Model model) {
        model.addAttribute("newPet", new Registration());
        model.addAttribute("registrations", registrationService.getRecentFCFS());
        return "registration";
    }

    @PostMapping("/save-registration")
    public String saveRegistration(@ModelAttribute("newPet") Registration registration) {
        if ("Both".equalsIgnoreCase(registration.getServiceRequired())) {
            registration.setSelectedServices("Grooming,Veterinary");
        } else {
            registration.setSelectedServices(registration.getServiceRequired());
        }
        registrationService.registerPet(registration);
        return "redirect:/registration";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/grooming")
    public String grooming() {
        return "grooming";
    }

    @GetMapping("/veterinary")
    public String veterinary() {
        return "veterinary";
    }

    @GetMapping("/billingdaycare")
    public String billingDaycare() {
        return "billingdaycare";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("registrations", registrationService.getAllFCFS());
        return "history";
    }
}
