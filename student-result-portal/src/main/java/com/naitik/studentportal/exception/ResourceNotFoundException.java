package com.naitik.studentportal.exception;

// Thrown when a resource (student / mark) is not found
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
