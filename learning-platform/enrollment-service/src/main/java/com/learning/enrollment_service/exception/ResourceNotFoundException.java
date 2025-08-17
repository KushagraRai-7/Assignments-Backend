package com.learning.enrollment_service.exception;

public class ResourceNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L; // Fixes warning
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
