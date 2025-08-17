package com.learning.classroom_service.exception;

public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L; // added this line ✅

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
