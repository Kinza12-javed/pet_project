package com.petcare.petcareosproject.repository;

import com.petcare.petcareosproject.model.VeterinaryTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VeterinaryTaskRepository extends JpaRepository<VeterinaryTask, Long> {
    // Priority Sorting: Lower priority number first (1=Emergency), then FCFS (arrivalTime)
    List<VeterinaryTask> findByTaskTypeAndStatusNotOrderByPriorityAscArrivalTimeAsc(String taskType, String status);
}