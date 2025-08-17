package com.healthcare.doctor_service.controller;

import com.healthcare.doctor_service.dto.DoctorDTO;
import com.healthcare.doctor_service.entity.Doctor;
import com.healthcare.doctor_service.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return service.getDoctorById(id);
    }

    @PostMapping
    public Doctor createDoctor(@Valid @RequestBody DoctorDTO dto) {
        return service.createDoctor(dto);
    }
}
