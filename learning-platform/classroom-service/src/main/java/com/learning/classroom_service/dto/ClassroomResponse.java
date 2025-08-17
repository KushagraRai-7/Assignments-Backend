package com.learning.classroom_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClassroomResponse {

    private Long id;
    private String classTitle;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String courseCode;
    private String teacherId;
}
