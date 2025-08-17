package com.learning.enrollment_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EnrollmentResponse {
    private Long id;
    private Long userId;
    private Long courseId;
    private String status;   // e.g. "ENROLLED"
}
