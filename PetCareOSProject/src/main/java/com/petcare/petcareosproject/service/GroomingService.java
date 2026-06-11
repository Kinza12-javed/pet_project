package com.petcare.petcareosproject.service;

import com.petcare.petcareosproject.model.GroomingTask;
import com.petcare.petcareosproject.repository.GroomingTaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class GroomingService {
    private final GroomingTaskRepository repository;

    private static final Map<String, Integer> SERVICE_BURST_TIMES = new HashMap<>();
    static {
        SERVICE_BURST_TIMES.put("Nail Trim", 3);
        SERVICE_BURST_TIMES.put("Ear Clean", 3);
        SERVICE_BURST_TIMES.put("Haircut", 4);
        SERVICE_BURST_TIMES.put("Bath", 5);
    }

    public GroomingService(GroomingTaskRepository repository) { this.repository = repository; }

    public GroomingTask addTask(GroomingTask task) {
        task.setArrivalTime(LocalDateTime.now()); // FCFS
        task.setStatus("PENDING");
        
        List<String> services = Arrays.asList(task.getSelectedServices().split(","));
        // SJF Sorting
        services.sort(Comparator.comparingInt(s -> SERVICE_BURST_TIMES.getOrDefault(s.trim(), 0)));
        
        task.setExecutionOrder(String.join(" -> ", services));
        return repository.save(task);
    }

    public List<GroomingTask> getPendingTasks() { return repository.findByStatusOrderByArrivalTimeAsc("PENDING"); }
    public List<GroomingTask> getCompletedTasks() { return repository.findByStatusOrderByArrivalTimeAsc("COMPLETED"); }
    
    public GroomingTask startProcessing(Long id) {
        GroomingTask task = repository.findById(id).orElseThrow();
        task.setStatus("PROCESSING");
        return repository.save(task);
    }
    
    public GroomingTask completeTask(Long id) {
        GroomingTask task = repository.findById(id).orElseThrow();
        task.setStatus("COMPLETED");
        return repository.save(task);
    }
}