package com.petcare.petcareosproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "veterinary_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VeterinaryTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "pet_name", nullable = false)
    private String petName;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "task_type", nullable = false) // DOCTOR or MEDICINE
    private String taskType;

    @Column(name = "priority", nullable = false) // 1 for EMERGENCY, 2 for NORMAL
    private Integer priority;

    @Column(name = "check_in_type", nullable = false) // EMERGENCY or NORMAL
    private String checkInType;

    @Column(name = "status", nullable = false) // WAITING, WITH_DOCTOR, DISPENSING, COMPLETED
    private String status;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime;
}