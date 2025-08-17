package com.healthcare.billing_service.controller;

import com.healthcare.billing_service.dto.BillDTO;
import com.healthcare.billing_service.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bills")
public class BillController {

    @Autowired
    private BillService service;

    @PostMapping
    public BillDTO generateBill(@RequestBody BillDTO dto) {
        return service.generateBill(dto);
    }

    @GetMapping("/patient/{patientId}")
    public List<BillDTO> getBillsByPatient(@PathVariable Long patientId) {
        return service.getBillsByPatient(patientId);
    }
}
