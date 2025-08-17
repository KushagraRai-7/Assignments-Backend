package com.healthcare.billing_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;
    private Long appointmentId;

    private BigDecimal amount;
    private String status;   // PENDING, PAID, FAILED
    private String insuranceProvider;
    private String insuranceClaimStatus;

    private LocalDate billingDate;
}
