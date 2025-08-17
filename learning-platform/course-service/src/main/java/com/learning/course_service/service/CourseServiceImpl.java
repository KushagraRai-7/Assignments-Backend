package com.learning.course_service.service;

import com.learning.course_service.dto.CourseRequest;
import com.learning.course_service.dto.CourseResponse;
import com.learning.course_service.entity.Course;
import com.learning.course_service.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseResponse createCourse(CourseRequest request) {
        Course course = new Course();
        course.setName(request.getName());
        course.setDescription(request.getDescription());
        course.setTeacherId(request.getTeacherId());

        Course saved = courseRepository.save(course);

        return new CourseResponse(
                saved.getId(),
                saved.getName(),
                saved.getDescription(),
                saved.getTeacherId()
        );
    }

    @Override
    public CourseResponse getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getDescription(),
                course.getTeacherId()
        );
    }

    @Override
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(c -> new CourseResponse(
                        c.getId(),
                        c.getName(),
                        c.getDescription(),
                        c.getTeacherId()))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
