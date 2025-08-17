package com.learning.course_service.service;

import com.learning.course_service.dto.CourseRequest;
import com.learning.course_service.dto.CourseResponse;

import java.util.List;

public interface CourseService {

    CourseResponse createCourse(CourseRequest request);

    CourseResponse getCourseById(Long id);

    List<CourseResponse> getAllCourses();

    void deleteCourse(Long id);
}
