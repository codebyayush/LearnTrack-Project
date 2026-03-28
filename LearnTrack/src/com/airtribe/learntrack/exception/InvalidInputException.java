package com.airtribe.learntrack.exception;

/**
 * Custom exception thrown when invalid input is provided by the user.
 * Extends RuntimeException to make it an unchecked exception.
 */
public class InvalidInputException extends RuntimeException {
    
    /**
     * Default constructor.
     */
    public InvalidInputException() {
        super("Invalid input provided");
    }
    
    /**
     * Constructor with a custom error message.
     * 
     * @param message the detail message
     */
    public InvalidInputException(String message) {
        super(message);
    }
    
    /**
     * Constructor with a custom message and cause.
     * 
     * @param message the detail message
     * @param cause the cause (another exception)
     */
    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
