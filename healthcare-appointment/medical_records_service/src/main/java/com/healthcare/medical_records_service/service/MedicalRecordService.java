package com.healthcare.medical_records_service.service;

import com.healthcare.medical_records_service.dto.MedicalRecordDTO;
import com.healthcare.medical_records_service.entity.MedicalRecord;
import com.healthcare.medical_records_service.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository repository;

    public MedicalRecordDTO addRecord(MedicalRecordDTO dto) {
        MedicalRecord record = MedicalRecord.builder()
                .patientId(dto.getPatientId())
                .doctorId(dto.getDoctorId())
                .visitDate(dto.getVisitDate())
                .diagnosis(dto.getDiagnosis())
                .prescription(dto.getPrescription())
                .testResults(dto.getTestResults())
                .build();

        MedicalRecord saved = repository.save(record);
        dto.setId(saved.getId());
        return dto;
    }

    public List<MedicalRecordDTO> getRecordsByPatient(Long patientId) {
        return repository.findByPatientId(patientId).stream()
                .map(r -> MedicalRecordDTO.builder()
                        .id(r.getId())
                        .patientId(r.getPatientId())
                        .doctorId(r.getDoctorId())
                        .visitDate(r.getVisitDate())
                        .diagnosis(r.getDiagnosis())
                        .prescription(r.getPrescription())
                        .testResults(r.getTestResults())
                        .build()
                )
                .collect(Collectors.toList());
    }
}
