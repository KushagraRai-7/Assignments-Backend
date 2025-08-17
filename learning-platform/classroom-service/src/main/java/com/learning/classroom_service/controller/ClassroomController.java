package com.learning.classroom_service.controller;

import com.learning.classroom_service.dto.ClassroomRequest;
import com.learning.classroom_service.dto.ClassroomResponse;
import com.learning.classroom_service.service.ClassroomService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classrooms")
public class ClassroomController {

    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    // Health check
    @GetMapping("/ping")
    public String ping() {
        return "Classroom Service is running ✅";
    }

    @PostMapping("/create")
    public ResponseEntity<ClassroomResponse> create(@Valid @RequestBody ClassroomRequest request) {
        return ResponseEntity.ok(classroomService.createClassroom(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassroomResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(classroomService.getClassroomById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClassroomResponse>> getAll() {
        return ResponseEntity.ok(classroomService.getAllClassrooms());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        classroomService.deleteClassroom(id);
        return ResponseEntity.ok("Classroom deleted successfully ✅");
    }
}
