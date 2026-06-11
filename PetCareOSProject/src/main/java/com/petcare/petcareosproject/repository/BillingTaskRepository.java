package com.petcare.petcareosproject.repository;

import com.petcare.petcareosproject.model.BillingTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BillingTaskRepository extends JpaRepository<BillingTask, Long> {
    List<BillingTask> findByStatusOrderByArrivalTimeAsc(String status); // Round Robin Queue order
}