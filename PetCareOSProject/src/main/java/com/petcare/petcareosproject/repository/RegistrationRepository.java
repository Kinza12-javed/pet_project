package com.petcare.petcareosproject.repository;

import com.petcare.petcareosproject.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findAllByOrderByArrivalTimeAsc(); // FCFS
    List<Registration> findTop5ByOrderByArrivalTimeAsc();
}