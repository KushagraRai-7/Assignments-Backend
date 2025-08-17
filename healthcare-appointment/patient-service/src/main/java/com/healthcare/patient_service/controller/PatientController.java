package com.healthcare.patient_service.controller;

import com.healthcare.patient_service.dto.PatientDTO;
import com.healthcare.patient_service.entity.Patient;
import com.healthcare.patient_service.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return service.getPatientById(id);
    }

    @PostMapping
    public Patient createPatient(@Valid @RequestBody PatientDTO dto) {
        return service.createPatient(dto);
    }
}
