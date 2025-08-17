package com.learning.assessment_service.controller;

import com.learning.assessment_service.dto.SubmissionDTO;
import com.learning.assessment_service.entity.Submission;
import com.learning.assessment_service.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public Submission submitAssessment(@RequestBody SubmissionDTO dto) {
        return submissionService.submitAssessment(dto);
    }

    @GetMapping("/assessment/{assessmentId}")
    public List<Submission> getSubmissionsByAssessment(@PathVariable Long assessmentId) {
        return submissionService.getSubmissionsByAssessment(assessmentId);
    }

    @GetMapping("/student/{studentId}")
    public List<Submission> getSubmissionsByStudent(@PathVariable Long studentId) {
        return submissionService.getSubmissionsByStudent(studentId);
    }
}
