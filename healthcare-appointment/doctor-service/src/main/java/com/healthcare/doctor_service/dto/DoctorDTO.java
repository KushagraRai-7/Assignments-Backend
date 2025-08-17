package com.healthcare.doctor_service.dto;

import jakarta.validation.constraints.NotBlank;

public class DoctorDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String specialization;

    private String availableSlots; // can be refined later (JSON, separate table, etc.)

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(String availableSlots) { this.availableSlots = availableSlots; }
}
