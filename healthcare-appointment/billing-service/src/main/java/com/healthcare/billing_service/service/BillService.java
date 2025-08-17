package com.healthcare.billing_service.service;

import com.healthcare.billing_service.dto.BillDTO;
import com.healthcare.billing_service.entity.Bill;
import com.healthcare.billing_service.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BillService {

    @Autowired
    private BillRepository repository;

    public BillDTO generateBill(BillDTO dto) {
        Bill bill = Bill.builder()
                .patientId(dto.getPatientId())
                .appointmentId(dto.getAppointmentId())
                .amount(dto.getAmount())
                .status(dto.getStatus())
                .insuranceProvider(dto.getInsuranceProvider())
                .insuranceClaimStatus(dto.getInsuranceClaimStatus())
                .billingDate(dto.getBillingDate())
                .build();

        Bill saved = repository.save(bill);
        dto.setId(saved.getId());
        return dto;
    }

    public List<BillDTO> getBillsByPatient(Long patientId) {
        return repository.findByPatientId(patientId).stream()
                .map(b -> BillDTO.builder()
                        .id(b.getId())
                        .patientId(b.getPatientId())
                        .appointmentId(b.getAppointmentId())
                        .amount(b.getAmount())
                        .status(b.getStatus())
                        .insuranceProvider(b.getInsuranceProvider())
                        .insuranceClaimStatus(b.getInsuranceClaimStatus())
                        .billingDate(b.getBillingDate())
                        .build()
                )
                .collect(Collectors.toList());
    }
}
