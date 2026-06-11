package com.petcare.petcareosproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "daycare_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DaycareTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "pet_name", nullable = false)
    private String petName;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "status", nullable = false) // WAITING, PLAYING, FINISHED
    private String status;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime; // For Round Robin Queue order

    @Column(name = "burst_time")
    private Integer burstTime;

    @Column(name = "remaining_time")
    private Integer remainingTime;
}