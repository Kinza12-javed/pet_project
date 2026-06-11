package com.petcare.petcareosproject.repository;

import com.petcare.petcareosproject.model.DaycareTask;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DaycareTaskRepository extends JpaRepository<DaycareTask, Long> {
    List<DaycareTask> findByStatusNotOrderByArrivalTimeAsc(String status); // Active RR Queue
    List<DaycareTask> findByStatusOrderByArrivalTimeAsc(String status); // Completed logs
}