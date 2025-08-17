package com.learning.enrollment_service.service;

import com.learning.enrollment_service.entity.Enrollment;
import com.learning.enrollment_service.exception.ResourceNotFoundException;
import com.learning.enrollment_service.repository.EnrollmentRepository;
import com.learning.enrollment_service.service.EnrollmentService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentServiceImpl(EnrollmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Enrollment enrollUser(Enrollment enrollment) {
        return repository.save(enrollment);
    }

    @Override
    public Enrollment getEnrollmentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id " + id));
    }

    @Override
    public List<Enrollment> getAllEnrollments() {
        return repository.findAll();
    }

    @Override
    public void deleteEnrollment(Long id) {
        Enrollment enrollment = getEnrollmentById(id);
        repository.delete(enrollment);
    }
}
