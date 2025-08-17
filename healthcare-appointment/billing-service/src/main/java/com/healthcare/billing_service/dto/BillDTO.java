package com.healthcare.billing_service.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillDTO {
    private Long id;
    private Long patientId;
    private Long appointmentId;
    private BigDecimal amount;
    private String status;
    private String insuranceProvider;
    private String insuranceClaimStatus;
    private LocalDate billingDate;
}
