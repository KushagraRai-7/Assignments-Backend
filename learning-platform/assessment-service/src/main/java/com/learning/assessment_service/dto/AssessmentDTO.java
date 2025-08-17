// dto/AssessmentDTO.java
package com.learning.assessment_service.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AssessmentDTO {
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private Long courseId;
}
