package com.airtribe.librarymanagement.util;

import com.airtribe.librarymanagement.exception.InvalidInputException;

/**
 * Utility class for validating user input.
 * Provides methods to validate book details, patron details, and menu choices.
 */
public class InputValidator {

    /**
     * Validates if a string is a valid title or author (non-empty).
     *
     * @param text the text to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * Validates if a string is a valid ISBN (10 or 13 digits).
     *
     * @param isbn the ISBN to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return false;
        }
        String cleanIsbn = isbn.replaceAll("-", "").replaceAll(" ", "");
        return cleanIsbn.matches("\\d{10}|\\d{13}");
    }

    /**
     * Validates if a publication year is valid (positive and reasonable).
     *
     * @param year the year to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPublicationYear(int year) {
        return year > 0 && year <= java.time.Year.now().getValue();
    }

    /**
     * Validates if a string is a valid email format (basic validation).
     *
     * @param email the email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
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
}