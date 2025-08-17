package com.learning.classroom_service.service;

import com.learning.classroom_service.dto.ClassroomRequest;
import com.learning.classroom_service.dto.ClassroomResponse;
import com.learning.classroom_service.entity.Classroom;
import com.learning.classroom_service.exception.ResourceNotFoundException;
import com.learning.classroom_service.repository.ClassroomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository repository;

    public ClassroomServiceImpl(ClassroomRepository repository) {
        this.repository = repository;
    }

    @Override
    public ClassroomResponse createClassroom(ClassroomRequest request) {
        Classroom classroom = Classroom.builder()
                .classTitle(request.getClassTitle())
                .description(request.getDescription())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .courseCode(request.getCourseCode())
                .teacherId(request.getTeacherId())
                .build();
        return mapToResponse(repository.save(classroom));
    }

    @Override
    public ClassroomResponse getClassroomById(Long id) {
        Classroom classroom = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classroom not found with id: " + id));
        return mapToResponse(classroom);
    }

    @Override
    public List<ClassroomResponse> getAllClassrooms() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteClassroom(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Classroom not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private ClassroomResponse mapToResponse(Classroom classroom) {
        return ClassroomResponse.builder()
                .id(classroom.getId())
                .classTitle(classroom.getClassTitle())
                .description(classroom.getDescription())
                .startTime(classroom.getStartTime())
                .endTime(classroom.getEndTime())
                .courseCode(classroom.getCourseCode())
                .teacherId(classroom.getTeacherId())
                .build();
    }
}
