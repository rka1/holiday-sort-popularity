package com.example.sortpopularity.exception;

/**
 * Custom exception thrown when resource is not found
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}