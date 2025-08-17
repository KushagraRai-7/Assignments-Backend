package com.healthcare.patient_service.service;

import com.healthcare.patient_service.dto.PatientDTO;
import com.healthcare.patient_service.entity.Patient;

import java.util.List;

public interface PatientService {
    Patient createPatient(PatientDTO patientDTO);
    List<Patient> getAllPatients();
    Patient getPatientById(Long id);
}
