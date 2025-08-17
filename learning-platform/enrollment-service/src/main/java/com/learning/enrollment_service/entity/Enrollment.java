package com.learning.enrollment_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;     // Reference to User Service
    private Long courseId;   // Reference to Course Service
    private Long classroomId; // Reference to Classroom Service

    private String status;   // e.g., ACTIVE, COMPLETED, DROPPED
}
