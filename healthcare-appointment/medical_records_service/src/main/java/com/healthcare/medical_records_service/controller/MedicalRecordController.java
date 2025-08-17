package com.healthcare.medical_records_service.controller;

import com.healthcare.medical_records_service.dto.MedicalRecordDTO;
import com.healthcare.medical_records_service.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medical-records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService service;

    @PostMapping
    public MedicalRecordDTO addRecord(@RequestBody MedicalRecordDTO dto) {
        return service.addRecord(dto);
    }

    @GetMapping("/patient/{patientId}")
    public List<MedicalRecordDTO> getRecordsByPatient(@PathVariable Long patientId) {
        return service.getRecordsByPatient(patientId);
    }
}
