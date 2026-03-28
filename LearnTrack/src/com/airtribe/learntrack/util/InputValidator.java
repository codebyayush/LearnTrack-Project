package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Utility class for validating user input.
 * Provides methods to validate names, email, duration, and menu choices.
 */
public class InputValidator {
    
    /**
     * Validates if a string is a valid name (non-empty, contains only letters and spaces).
     * 
     * @param name the name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.matches("^[a-zA-Z\\s]+$");
    }
    
    /**
     * Validates if a string is a valid email format (basic validation).
     * 
     * @param email the email to validate
     * @return 
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    /**
     * Validates if a string is a valid batch name (non-empty).
     * 
     * @param batch the batch to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidBatch(String batch) {
        return batch != null && !batch.trim().isEmpty();
    }
    
    /**
     * Validates if a string is a valid course name (non-empty).
     * 
     * @param courseName 
     * @return 
     */
    public static boolean isValidCourseName(String courseName) {
        return courseName != null && !courseName.trim().isEmpty();
    }
    
    /**
     * Validates if a string is a valid course description (non-empty).
     * 
     * @param description the description to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidDescription(String description) {
        return description != null && !description.trim().isEmpty();
    }
    
    /**
     * Validates if a duration is valid (positive integer).
     * 
     * @param duration 
     * @return 
    public static boolean isValidDuration(int duration) {
        return duration > 0;
    }
    
    /**
     * Validates if a menu choice is valid (within expected range).
     * 
     * @param choice the user's menu choice
     * @param min the minimum valid choice (inclusive)
     * @param max the maximum valid choice (inclusive)
     * @return true if valid, false otherwise
     */
    public static boolean isValidMenuChoice(int choice, int min, int max) {
        return choice >= min && choice <= max;
    }
    
    /**
     * Parses a string to an integer with error handling.
     * Throws InvalidInputException if parsing fails.
     * 
     * @param input the string to parse
     * @return the parsed integer
     * @throws InvalidInputException if the string cannot be parsed as an integer
     */
    public static int parseInteger(String input) throws InvalidInputException {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input: '" + input + "' is not a valid integer");
        }
    }

     public static boolean isValidDuration(int duration) {
        return duration > 0;
    }
}
