package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Student entities.
 * Handles all business logic for adding, removing, updating, and retrieving students.
 */
public class StudentService {
    
    private List<Student> students;
    
    /**
     * Constructor initializing the students list.
     */
    public StudentService() {
        this.students = new ArrayList<>();
    }
    
    /**
     * Adds a new student to the system.
     * Automatically assigns an ID to the student.
     * 
     * @param firstName the student's first name
     * @param lastName the student's last name
     * @param email the student's email
     * @param batch the student's batch/cohort
     * @return the newly created student with assigned ID
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        students.add(student);
        return student;
    }
    
    /**
     * Removes a student from the system by marking them as inactive.
     * (Soft delete - data is preserved, only status changes)
     * 
     * @param studentId the ID of the student to deactivate
     * @throws EntityNotFoundException if student is not found
     */
    public void deactivateStudent(int studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }
        student.setActive(false);
    }
    
    /**
     * Reactivates a deactivated student.
     * 
     * @param studentId the ID of the student to reactivate
     * @throws EntityNotFoundException if student is not found
     */
    public void activateStudent(int studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }
        student.setActive(true);
    }
    
    /**
     * Updates student information.
     * Only updates non-empty fields.
     * 
     * @param studentId the ID of the student to update
     * @param firstName the new first name (null to skip update)
     * @param lastName the new last name (null to skip update)
     * @param email the new email (null to skip update)
     * @param batch the new batch (null to skip update)
     * @throws EntityNotFoundException if student is not found
     */
    public void updateStudent(int studentId, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(studentId);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + studentId + " not found");
        }
        
        if (firstName != null && !firstName.isEmpty()) {
            student.setFirstName(firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            student.setLastName(lastName);
        }
        if (email != null && !email.isEmpty()) {
            student.setEmail(email);
        }
        if (batch != null && !batch.isEmpty()) {
            student.setBatch(batch);
        }
    }
    
    /**
     * Finds a student by ID.
     * 
     * @param studentId the ID to search for
     * @return the student if found, null otherwise
     */
    public Student findStudentById(int studentId) {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        return null;
    }
    
    /**
     * Retrieves all students in the system.
     * 
     * @return a list of all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    /**
     * Retrieves all active students.
     * 
     * @return a list of active students only
     */
    public List<Student> getAllActiveStudents() {
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }
    
    /**
     * Finds students by batch name.
     * 
     * @param batch the batch name to search for
     * @return a list of students in the specified batch
     */
    public List<Student> findStudentsByBatch(String batch) {
        List<Student> batchStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.getBatch().equalsIgnoreCase(batch)) {
                batchStudents.add(student);
            }
        }
        return batchStudents;
    }
    
    /**
     * Gets the total number of students.
     * 
     * @return the number of students
     */
    public int getTotalStudents() {
        return students.size();
    }
    
    /**
     * Gets the total number of active students.
     * 
     * @return the number of active students
     */
    public int getTotalActiveStudents() {
        int count = 0;
        for (Student student : students) {
            if (student.isActive()) {
                count++;
            }
        }
        return count;
    }
}
