package com.petcare.petcareosproject.service;

import com.petcare.petcareosproject.model.Registration;
import com.petcare.petcareosproject.model.BillingTask;
import com.petcare.petcareosproject.model.GroomingTask;
import com.petcare.petcareosproject.model.VeterinaryTask;
import com.petcare.petcareosproject.repository.RegistrationRepository;
import com.petcare.petcareosproject.repository.BillingTaskRepository;
import com.petcare.petcareosproject.repository.GroomingTaskRepository;
import com.petcare.petcareosproject.repository.VeterinaryTaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class RegistrationService {
    private final RegistrationRepository repository;
    private final GroomingTaskRepository groomingRepo;
    private final VeterinaryTaskRepository veterinaryRepo;
    private final BillingTaskRepository billingRepo;

    private static final Map<String, Integer> SERVICE_BURST_TIMES = new HashMap<>();
    static {
        SERVICE_BURST_TIMES.put("Billing", 2);
        SERVICE_BURST_TIMES.put("Veterinary", 8);
        SERVICE_BURST_TIMES.put("Grooming", 10);
    }

    public RegistrationService(RegistrationRepository repository, GroomingTaskRepository groomingRepo,
                               VeterinaryTaskRepository veterinaryRepo, BillingTaskRepository billingRepo) {
        this.repository = repository;
        this.groomingRepo = groomingRepo;
        this.veterinaryRepo = veterinaryRepo;
        this.billingRepo = billingRepo;
    }

    public Registration registerPet(Registration reg) {
        reg.setArrivalTime(LocalDateTime.now()); // FCFS logic
        
        List<String> services = new ArrayList<>(Arrays.asList(reg.getSelectedServices().split(",")));
        if (!services.contains("Billing")) services.add("Billing"); // Mandatory

        // SJF Sorting Logic
        services.sort(Comparator.comparingInt(s -> SERVICE_BURST_TIMES.getOrDefault(s, 0)));

        int totalTime = services.stream().mapToInt(s -> SERVICE_BURST_TIMES.getOrDefault(s, 0)).sum();

        reg.setExecutionOrder(String.join(" -> ", services));
        reg.setProcessingTime(totalTime);
        reg.setSelectedServices(String.join(",", services));
        
        Registration saved = repository.save(reg);

        // --- AUTOMATIC TASK DISPATCHING ---
        // 1. Billing task is mandatory
        BillingTask billingTask = new BillingTask();
        billingTask.setPetName(saved.getPetName());
        billingTask.setOwnerName(saved.getOwnerName());
        billingTask.setAmount(50.0 + (services.size() - 1) * 30.0); // Base $50 + $30 per extra service
        billingTask.setStatus("PENDING");
        billingTask.setArrivalTime(LocalDateTime.now());
        billingTask.setBurstTime(12); // Default simulated billing time (seconds)
        billingTask.setRemainingTime(12);
        billingRepo.save(billingTask);

        // 2. Grooming task
        if (services.contains("Grooming")) {
            GroomingTask groomingTask = new GroomingTask();
            groomingTask.setPetName(saved.getPetName());
            groomingTask.setSelectedServices("Bath,Haircut");
            groomingTask.setStatus("PENDING");
            groomingTask.setArrivalTime(LocalDateTime.now());
            groomingTask.setExecutionOrder("Haircut -> Bath"); // SJF sorted: Haircut (4s) -> Bath (5s)
            groomingRepo.save(groomingTask);
        }

        // 3. Veterinary task
        if (services.contains("Veterinary")) {
            VeterinaryTask vetTask = new VeterinaryTask();
            vetTask.setPetName(saved.getPetName());
            vetTask.setOwnerName("Routine Checkup"); // Used as symptoms metadata
            vetTask.setTaskType("DOCTOR");
            vetTask.setPriority(2); // Normal
            vetTask.setCheckInType("NORMAL");
            vetTask.setStatus("WAITING");
            vetTask.setArrivalTime(LocalDateTime.now());
            veterinaryRepo.save(vetTask);
        }

        return saved;
    }

    public List<Registration> getAllFCFS() { return repository.findAllByOrderByArrivalTimeAsc(); }
    public List<Registration> getRecentFCFS() { return repository.findTop5ByOrderByArrivalTimeAsc(); }
    public void deleteRegistration(Long id) { repository.deleteById(id); }
}