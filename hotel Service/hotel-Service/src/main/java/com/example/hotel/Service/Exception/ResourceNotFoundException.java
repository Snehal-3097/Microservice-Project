package com.example.hotel.Service.Exception;

public class ResourceNotFoundException extends RuntimeException {

    // Default constructor
    public ResourceNotFoundException() {
        super("Resource not found on server!");
    }

    // Constructor with custom message
    public ResourceNotFoundException(String message) {
        super(message);
    }
}