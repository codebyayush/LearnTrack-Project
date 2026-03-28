package com.airtribe.learntrack.entity;

/**
 * Student class extending Person.
 * Demonstrates inheritance by extending Person and adding student-specific fields.
 * Also demonstrates constructor overloading.
 */
public class Student extends Person {
    
    private String batch;
    private boolean active;
    
    /**
     * Default constructor.
     * Calls the parent class (Person) constructor.
     */
    public Student() {
        super();
        this.batch = "";
        this.active = true;
    }
    
    /**
     * Parameterized constructor with all fields including inherited ones.
     * Demonstrates use of super() to call parent constructor.
     * 
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email address
     * @param batch the batch/cohort name
     */
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }
    
    /**
     * Constructor without email (Constructor Overloading).
     * Useful when creating a student without an email initially.
     * 
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param batch the batch/cohort name
     */
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = true;
    }
    
    // Getters and Setters for Student-specific fields
    
    /**
     * Gets the student's batch/cohort name.
     * 
     * @return the batch name
     */
    public String getBatch() {
        return batch;
    }
    
    /**
     * Sets the student's batch/cohort name.
     * 
     * @param batch the batch name to set
     */
    public void setBatch(String batch) {
        this.batch = batch;
    }
    
    /**
     * Checks if the student is active.
     * 
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return active;
    }
    
    /**
     * Sets the student's active status.
     * 
     * @param active the active status to set
     */
    public void setActive(boolean active) {
        this.active = active;
    }
    
    /**
     * Overrides the parent's getDisplayName() method.
     * Demonstrates polymorphism by providing Student-specific display name.
     * 
     * @return the display name with batch and active status
     */
    @Override
    public String getDisplayName() {
        String status = active ? "ACTIVE" : "INACTIVE";
        return getFullName() + " (" + getEmail() + ") [Batch: " + batch + "] [Status: " + status + "]";
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }
}
