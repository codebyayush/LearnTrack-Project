package com.airtribe.learntrack.entity;

/**
 * Course class representing a training course.
 * Demonstrates encapsulation with private fields and public getters/setters.
 */
public class Course {
    
    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;
    
    public Course() {
        this.id = 0;
        this.courseName = "";
        this.description = "";
        this.durationInWeeks = 0;
        this.active = true;
    }
    
    /**
     * Parameterized constructor with all fields.
     * 
     * @param id the unique identifier
     * @param courseName the name of the course
     * @param description the course description
     * @param durationInWeeks the duration in weeks
     */
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }
    
    /**
     * Constructor without ID (for new courses before ID assignment).
     * 
     * @param courseName the name of the course
     * @param description the course description
     * @param durationInWeeks the duration in weeks
     */
    public Course(String courseName, String description, int durationInWeeks) {
        this(0, courseName, description, durationInWeeks);
    }
    
    // Getters and Setters (Encapsulation)
    
    /**
     * Gets the course ID.
     * 
     * @return the ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Sets the course ID.
     * 
     * @param id the ID to set
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Gets the course name.
     * 
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }
    
    /**
     * Sets the course name.
     * 
     * @param courseName the course name to set
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    /**
     * Gets the course description.
     * 
     * @return the description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Sets the course description.
     * 
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Gets the course duration in weeks.
     * 
     * @return the duration in weeks
     */
    public int getDurationInWeeks() {
        return durationInWeeks;
    }
    
    /**
     * Sets the course duration in weeks.
     * 
     * @param durationInWeeks the duration in weeks to set
     */
    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }
    
    /**
     * Checks if the course is active.
     * 
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return active;
    }
    
    /**
     * Sets the course's active status.
     * 
     * @param active the active status to set
     */
    public void setActive(boolean active) {
        this.active = active;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", description='" + description + '\'' +
                ", durationInWeeks=" + durationInWeeks +
                ", active=" + active +
                '}';
    }
}
