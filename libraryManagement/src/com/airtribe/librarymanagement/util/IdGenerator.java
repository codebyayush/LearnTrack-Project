package com.airtribe.librarymanagement.util;

/**
 * Utility class for generating unique IDs.
 * Uses static counters to generate sequential IDs for patrons and books.
 */
public class IdGenerator {

    private static int patronIdCounter = 1;
    private static int bookIdCounter = 1;

    /**
     * Generates and returns the next patron ID.
     * Each call increments the counter and returns the new value.
     *
     * @return the next unique patron ID
     */
    public static int getNextPatronId() {
        return patronIdCounter++;
    }

    /**
     * Generates and returns the next book ID.
     * Each call increments the counter and returns the new value.
     *
     * @return the next unique book ID
     */
    public static int getNextBookId() {
        return bookIdCounter++;
    }
}