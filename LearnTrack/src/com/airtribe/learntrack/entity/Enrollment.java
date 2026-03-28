package com.airtribe.learntrack.entity;

import java.time.LocalDate;

/**
 * Enrollment class representing the enrollment of a student in a course.
 * Demonstrates encapsulation with private fields and public getters/setters.
 */
public class Enrollment {
    
    public static final String STATUS_ACTIVE = "ACTIVE";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    
    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private String status;
    
    /**
     * Default constructor.
     * Initializes all fields to default values.
     */
    public Enrollment() {
        this.id = 0;
        this.studentId = 0;
        this.courseId = 0;
        this.enrollmentDate = LocalDate.now();
        this.status = STATUS_ACTIVE;
    }
    
    /**
     * Parameterized constructor with all fields.
     * 
     * @param id the unique identifier
     * @param studentId the ID of the student
     * @param courseId the ID of the course
     * @param enrollmentDate the date of enrollment
     * @param status the enrollment status
     */
    public Enrollment(int id, int studentId, int courseId, LocalDate enrollmentDate, String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }
    
    /**
     * Constructor for new enrollments (without ID, auto-set to TODAY).
     * 
     * @param studentId the ID of the student
     * @param courseId the ID of the course
     */
    public Enrollment(int studentId, int courseId) {
        this(0, studentId, courseId, LocalDate.now(), STATUS_ACTIVE);
    }
    
    // Getters and Setters (Encapsulation)
    
    /**
     * Gets the enrollment ID.
     * 
     * @return the ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Sets the enrollment ID.
     * 
     * @param id the ID to set
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Gets the student ID associated with this enrollment.
     * 
     * @return the student ID
     */
    public int getStudentId() {
        return studentId;
    }
    
    /**
     * Sets the student ID.
     * 
     * @param studentId the student ID to set
     */
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    /**
     * Gets the course ID associated with this enrollment.
     * 
     * @return the course ID
     */
    public int getCourseId() {
        return courseId;
    }
    
    /**
     * Sets the course ID.
     * 
     * @param courseId the course ID to set
     */
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
    
    /**
     * Gets the enrollment date.
     * 
     * @return the enrollment date
     */
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    
    /**
     * Sets the enrollment date.
     * 
     * @param enrollmentDate the enrollment date to set
     */
    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    
    /**
     * Gets the enrollment status.
     * 
     * @return the status (ACTIVE, COMPLETED, or CANCELLED)
     */
    public String getStatus() {
        return status;
    }
    
    /**
     * Sets the enrollment status.
     * Valid values: ACTIVE, COMPLETED, CANCELLED
     * 
     * @param status the status to set
     */
    public void setStatus(String status) {
        if (status.equals(STATUS_ACTIVE) || status.equals(STATUS_COMPLETED) || status.equals(STATUS_CANCELLED)) {
            this.status = status;
        } else {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", status='" + status + '\'' +
                '}';
    }
}
