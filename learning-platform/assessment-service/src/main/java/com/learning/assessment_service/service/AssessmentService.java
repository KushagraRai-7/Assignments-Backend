package com.learning.assessment_service.service;

import com.learning.assessment_service.dto.AssessmentDTO;
import com.learning.assessment_service.entity.Assessment;
import com.learning.assessment_service.repository.AssessmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssessmentService {

    private final AssessmentRepository assessmentRepository;

    public Assessment createAssessment(AssessmentDTO dto) {
        Assessment assessment = Assessment.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .dueDate(dto.getDueDate())
                .courseId(dto.getCourseId())
                .build();
        return assessmentRepository.save(assessment);
    }

    public List<Assessment> getAllAssessments() {
        return assessmentRepository.findAll();
    }

    public Assessment getAssessmentById(Long id) {
        return assessmentRepository.findById(id).orElseThrow();
    }
}
