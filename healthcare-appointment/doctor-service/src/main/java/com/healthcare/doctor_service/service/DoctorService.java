package com.healthcare.doctor_service.service;

import com.healthcare.doctor_service.dto.DoctorDTO;
import com.healthcare.doctor_service.entity.Doctor;

import java.util.List;

public interface DoctorService {
    Doctor createDoctor(DoctorDTO doctorDTO);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long id);
}
