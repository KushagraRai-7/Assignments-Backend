package com.learning.assessment_service.controller;

import com.learning.assessment_service.dto.AssessmentDTO;
import com.learning.assessment_service.entity.Assessment;
import com.learning.assessment_service.service.AssessmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assessments")
@RequiredArgsConstructor
public class AssessmentController {

    private final AssessmentService assessmentService;

    @PostMapping
    public Assessment createAssessment(@RequestBody AssessmentDTO dto) {
        return assessmentService.createAssessment(dto);
    }

    @GetMapping
    public List<Assessment> getAllAssessments() {
        return assessmentService.getAllAssessments();
    }

    @GetMapping("/{id}")
    public Assessment getAssessmentById(@PathVariable Long id) {
        return assessmentService.getAssessmentById(id);
    }
}
