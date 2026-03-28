package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Enrollment entities.
 * Handles all business logic for enrolling students, managing enrollments, and retrieving enrollment data.
 */
public class EnrollmentService {
    
    private List<Enrollment> enrollments;
    
    /**
     * Constructor initializing the enrollments list.
     */
    public EnrollmentService() {
        this.enrollments = new ArrayList<>();
    }
    
    /**
     * Enrolls a student in a course.
     * Automatically assigns an ID to the enrollment.
     * 
     * @param studentId the ID of the student
     * @param courseId the ID of the course
     * @return the newly created enrollment with assigned ID
     */
    public Enrollment enrollStudent(int studentId, int courseId) {
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, java.time.LocalDate.now(), Enrollment.STATUS_ACTIVE);
        enrollments.add(enrollment);
        return enrollment;
    }
    
    /**
     * Marks an enrollment as completed.
     * 
     * @param enrollmentId the ID of the enrollment to mark as completed
     * @throws EntityNotFoundException if enrollment is not found
     */
    public void completeEnrollment(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }
        enrollment.setStatus(Enrollment.STATUS_COMPLETED);
    }
    
    /**
     * Cancels an enrollment.
     * 
     * @param enrollmentId the ID of the enrollment to cancel
     * @throws EntityNotFoundException if enrollment is not found
     */
    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }
        enrollment.setStatus(Enrollment.STATUS_CANCELLED);
    }
    
    /**
     * Finds an enrollment by ID.
     * 
     * @param enrollmentId the ID to search for
     * @return the enrollment if found, null otherwise
     */
    public Enrollment findEnrollmentById(int enrollmentId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }
        return null;
    }
    
    /**
     * Retrieves all enrollments in the system.
     * 
     * @return a list of all enrollments
     */
    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }
    
    /**
     * Finds all enrollments for a specific student.
     * 
     * @param studentId the ID of the student
     * @return a list of enrollments for that student
     */
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        List<Enrollment> studentEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                studentEnrollments.add(enrollment);
            }
        }
        return studentEnrollments;
    }
    
    /**
     * Finds all active enrollments for a specific student.
     * 
     * @param studentId the ID of the student
     * @return a list of active enrollments for that student
     */
    public List<Enrollment> getActiveEnrollmentsByStudent(int studentId) {
        List<Enrollment> activeEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && enrollment.getStatus().equals(Enrollment.STATUS_ACTIVE)) {
                activeEnrollments.add(enrollment);
            }
        }
        return activeEnrollments;
    }
    
    /**
     * Finds all enrollments for a specific course.
     * 
     * @param courseId the ID of the course
     * @return a list of enrollments for that course
     */
    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        List<Enrollment> courseEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                courseEnrollments.add(enrollment);
            }
        }
        return courseEnrollments;
    }
    
    /**
     * Finds all active enrollments for a specific course.
     * 
     * @param courseId the ID of the course
     * @return a list of active enrollments for that course
     */
    public List<Enrollment> getActiveEnrollmentsByCourse(int courseId) {
        List<Enrollment> activeEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId && enrollment.getStatus().equals(Enrollment.STATUS_ACTIVE)) {
                activeEnrollments.add(enrollment);
            }
        }
        return activeEnrollments;
    }
    
    /**
     * Finds all enrollments with a specific status.
     * 
     * @param status the status to filter by (ACTIVE, COMPLETED, CANCELLED)
     * @return a list of enrollments with the specified status
     */
    public List<Enrollment> getEnrollmentsByStatus(String status) {
        List<Enrollment> statusEnrollments = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStatus().equals(status)) {
                statusEnrollments.add(enrollment);
            }
        }
        return statusEnrollments;
    }
    
    /**
     * Gets the total number of enrollments.
     * 
     * @return the number of enrollments
     */
    public int getTotalEnrollments() {
        return enrollments.size();
    }
    
    /**
     * Gets the total number of active enrollments.
     * 
     * @return the number of active enrollments
     */
    public int getTotalActiveEnrollments() {
        int count = 0;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStatus().equals(Enrollment.STATUS_ACTIVE)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Gets the number of students enrolled in a specific course.
     * 
     * @param courseId the ID of the course
     * @return the number of active students in that course
     */
    public int getStudentCountByCourse(int courseId) {
        return getActiveEnrollmentsByCourse(courseId).size();
    }
}
