package com.petcare.petcareosproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "grooming_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroomingTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "pet_name", nullable = false)
    private String petName;

    @Column(name = "selected_services", nullable = false) // e.g., "Nail Trim,Bath,Haircut"
    private String selectedServices;

    @Column(name = "execution_order") // SJF Sorted Order
    private String executionOrder;

    @Column(name = "status", nullable = false) // PENDING, PROCESSING, COMPLETED
    private String status;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime; // For FCFS
}