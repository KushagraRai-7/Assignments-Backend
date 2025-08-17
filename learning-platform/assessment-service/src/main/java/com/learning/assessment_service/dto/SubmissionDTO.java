package com.learning.assessment_service.dto;

import lombok.Data;

@Data
public class SubmissionDTO {
    private Long assessmentId;
    private Long studentId;
    private String answer;
}
