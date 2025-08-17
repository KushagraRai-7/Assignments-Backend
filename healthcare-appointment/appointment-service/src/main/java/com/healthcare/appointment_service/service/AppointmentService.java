package com.healthcare.appointment_service.service;

import com.healthcare.appointment_service.dto.AppointmentDTO;
import com.healthcare.appointment_service.entity.Appointment;

import java.util.List;

public interface AppointmentService {
    Appointment bookAppointment(AppointmentDTO dto);
    Appointment getAppointment(Long id);
    List<Appointment> getAllAppointments();
    void cancelAppointment(Long id);
}
