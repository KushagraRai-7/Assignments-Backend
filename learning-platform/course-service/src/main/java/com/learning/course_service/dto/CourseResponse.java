package com.learning.course_service.dto;

public class CourseResponse {

    private Long id;
    private String name;
    private String description;
    private Long teacherId;

    public CourseResponse(Long id, String name, String description, Long teacherId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.teacherId = teacherId;
    }

    // getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Long getTeacherId() { return teacherId; }
}
