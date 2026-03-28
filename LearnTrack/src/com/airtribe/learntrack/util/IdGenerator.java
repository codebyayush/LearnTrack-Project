package com.airtribe.learntrack.util;

/**
 * Utility class for generating unique IDs.
 * Uses static counters to generate sequential IDs for students, courses, and enrollments.
 */
public class IdGenerator {
    
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;
    
    /**
     * Generates and returns the next student ID.
     * Each call increments the counter and returns the new value.
     * 
     * @return the next unique student ID
     */
    public static int getNextStudentId() {
        return studentIdCounter++;
    }
    
    /**
     * Generates and returns the next course ID.
     * Each call increments the counter and returns the new value.
     * 
     * @return the next unique course ID
     */
    public static int getNextCourseId() {
        return courseIdCounter++;
    }
    
    /**
     * Generates and returns the next enrollment ID.
     * Each call increments the counter and returns the new value.
     * 
     * @return the next unique enrollment ID
     */
    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
