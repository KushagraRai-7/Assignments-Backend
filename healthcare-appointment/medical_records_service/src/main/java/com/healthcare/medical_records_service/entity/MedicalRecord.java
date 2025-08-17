package com.healthcare.medical_records_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "medical_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;   // from Patient Service
    private Long doctorId;    // from Doctor Service

    private LocalDate visitDate;
    private String diagnosis;
    private String prescription;
    private String testResults;
}
