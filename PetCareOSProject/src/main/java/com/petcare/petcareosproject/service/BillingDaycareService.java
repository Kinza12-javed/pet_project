package com.petcare.petcareosproject.service;

import com.petcare.petcareosproject.model.BillingTask;
import com.petcare.petcareosproject.model.DaycareTask;
import com.petcare.petcareosproject.repository.BillingTaskRepository;
import com.petcare.petcareosproject.repository.DaycareTaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillingDaycareService {
    private final BillingTaskRepository billingRepo;
    private final DaycareTaskRepository daycareRepo;

    public BillingDaycareService(BillingTaskRepository billingRepo, DaycareTaskRepository daycareRepo) {
        this.billingRepo = billingRepo;
        this.daycareRepo = daycareRepo;
    }

    // --- BILLING (Round Robin) ---
    public BillingTask addBillingTask(BillingTask task) {
        task.setArrivalTime(LocalDateTime.now());
        task.setStatus("PENDING");
        if (task.getBurstTime() != null && task.getRemainingTime() == null) {
            task.setRemainingTime(task.getBurstTime());
        }
        return billingRepo.save(task);
    }

    public List<BillingTask> getActiveBillingTasks() {
        return billingRepo.findByStatusOrderByArrivalTimeAsc("PENDING");
    }

    public BillingTask markPaid(Long id) {
        BillingTask task = billingRepo.findById(id).orElseThrow();
        task.setStatus("PAID"); // Process Terminated
        return billingRepo.save(task);
    }

    public BillingTask markIncomplete(Long id, Integer remainingTime) {
        BillingTask task = billingRepo.findById(id).orElseThrow();
        if (remainingTime != null) {
            task.setRemainingTime(remainingTime);
        }
        // Round Robin Queue Rotation: Update Arrival Time to NOW() to push it to the end of the queue
        task.setArrivalTime(LocalDateTime.now()); 
        return billingRepo.save(task);
    }

    // --- DAYCARE (Round Robin with Time Quantum) ---
    public DaycareTask addDaycareTask(DaycareTask task) {
        task.setArrivalTime(LocalDateTime.now());
        task.setStatus("WAITING");
        if (task.getBurstTime() != null && task.getRemainingTime() == null) {
            task.setRemainingTime(task.getBurstTime());
        }
        return daycareRepo.save(task);
    }

    public List<DaycareTask> getActiveDaycareTasks() {
        // Get tasks that are not FINISHED yet, ordered by queue (FCFS basis for RR)
        return daycareRepo.findByStatusNotOrderByArrivalTimeAsc("FINISHED");
    }

    public DaycareTask startPlay(Long id) {
        DaycareTask task = daycareRepo.findById(id).orElseThrow();
        task.setStatus("PLAYING"); // Timer starts on frontend
        return daycareRepo.save(task);
    }

    public DaycareTask finishPlay(Long id) {
        DaycareTask task = daycareRepo.findById(id).orElseThrow();
        task.setStatus("FINISHED"); // Process Terminated
        return daycareRepo.save(task);
    }

    public DaycareTask requestMoreTime(Long id, Integer remainingTime) {
        DaycareTask task = daycareRepo.findById(id).orElseThrow();
        task.setStatus("WAITING");
        if (remainingTime != null) {
            task.setRemainingTime(remainingTime);
        }
        // Round Robin Preemption: Push to end of the queue by updating arrival time
        task.setArrivalTime(LocalDateTime.now());
        return daycareRepo.save(task);
    }
}