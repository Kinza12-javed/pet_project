package com.petcare.petcareosproject.service;

import com.petcare.petcareosproject.model.VeterinaryTask;
import com.petcare.petcareosproject.repository.VeterinaryTaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VeterinaryService {
    private final VeterinaryTaskRepository repository;

    public VeterinaryService(VeterinaryTaskRepository repository) { this.repository = repository; }

    public VeterinaryTask checkIn(VeterinaryTask task) {
        task.setArrivalTime(LocalDateTime.now());
        task.setStatus("WAITING");
        // Priority Logic: Emergency = 1 (Highest), Normal = 2 (Lowest)
        task.setPriority(task.getCheckInType().equalsIgnoreCase("EMERGENCY") ? 1 : 2);
        return repository.save(task);
    }

    public List<VeterinaryTask> getActiveTasks(String type) {
        // Fetches WAITING tasks sorted by Priority ASC, ArrivalTime ASC (Preemption/Bubble up logic handled by DB sort)
        return repository.findByTaskTypeAndStatusNotOrderByPriorityAscArrivalTimeAsc(type, "COMPLETED");
    }

    public VeterinaryTask updateStatus(Long id, String newStatus) {
        VeterinaryTask task = repository.findById(id).orElseThrow();
        task.setStatus(newStatus); // WITH_DOCTOR, DISPENSING, COMPLETED
        return repository.save(task);
    }
}