package com.learning.classroom_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "classrooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String classTitle;

    private String description;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String courseCode; // Reference to course (will integrate later)

    private String teacherId; // Reference to user (teacher)
}
