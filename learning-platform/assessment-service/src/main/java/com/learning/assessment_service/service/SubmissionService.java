package com.learning.assessment_service.service;

import com.learning.assessment_service.dto.SubmissionDTO;
import com.learning.assessment_service.entity.Submission;
import com.learning.assessment_service.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public Submission submitAssessment(SubmissionDTO dto) {
        Submission submission = Submission.builder()
                .assessmentId(dto.getAssessmentId())
                .studentId(dto.getStudentId())
                .answer(dto.getAnswer())
                .submittedAt(LocalDateTime.now())
                .grade(null) // grading logic later
                .build();
        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByAssessment(Long assessmentId) {
        return submissionRepository.findByAssessmentId(assessmentId);
    }

    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }
}
