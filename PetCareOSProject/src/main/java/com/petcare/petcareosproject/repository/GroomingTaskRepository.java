package com.petcare.petcareosproject.repository;

import com.petcare.petcareosproject.model.GroomingTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GroomingTaskRepository extends JpaRepository<GroomingTask, Long> {
    List<GroomingTask> findByStatusOrderByArrivalTimeAsc(String status); // FCFS for Pending/Completed
}