package com.learning.enrollment_service.service;

import com.learning.enrollment_service.entity.Enrollment;
import java.util.List;

public interface EnrollmentService {
    Enrollment enrollUser(Enrollment enrollment);
    Enrollment getEnrollmentById(Long id);
    List<Enrollment> getAllEnrollments();
    void deleteEnrollment(Long id);
}
