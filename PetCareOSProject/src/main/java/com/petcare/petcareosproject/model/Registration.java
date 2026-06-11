package com.petcare.petcareosproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "pet_registrations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "pet_name", nullable = false)
    private String petName;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "selected_services", nullable = true) // e.g., "Grooming,Veterinary"
    private String selectedServices;

    @Column(name = "execution_order") // e.g., "Billing -> Veterinary -> Grooming" (SJF Result)
    private String executionOrder;

    @Column(name = "processing_time")
    private Integer processingTime;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime; // For FCFS

    @Column(name = "species")
    private String species;

    @Column(name = "age")
    private Integer age;

    @Column(name = "contact")
    private String contact;

    @Column(name = "service_required")
    private String serviceRequired;
}