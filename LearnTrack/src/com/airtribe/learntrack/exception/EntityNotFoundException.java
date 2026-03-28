package com.airtribe.learntrack.exception;

/**
 * Custom exception thrown when an entity (Student, Course, Enrollment) is not found.
 * Extends RuntimeException to make it an unchecked exception.
 */
public class EntityNotFoundException extends RuntimeException {
    
    /**
     * Default constructor.
     */
    public EntityNotFoundException() {
        super("Entity not found");
    }
    
    /**
     * Constructor with a custom error message.
     * 
     * @param message the detail message
     */
    public EntityNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Constructor with a custom message and cause.
     * 
     * @param message the detail message
     * @param cause the cause (another exception)
     */
    public EntityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
