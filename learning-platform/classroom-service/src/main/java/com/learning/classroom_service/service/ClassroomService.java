package com.learning.classroom_service.service;

import com.learning.classroom_service.dto.ClassroomRequest;
import com.learning.classroom_service.dto.ClassroomResponse;

import java.util.List;

public interface ClassroomService {
    ClassroomResponse createClassroom(ClassroomRequest request);
    ClassroomResponse getClassroomById(Long id);
    List<ClassroomResponse> getAllClassrooms();
    void deleteClassroom(Long id);
}
