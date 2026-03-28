package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing Course entities.
 * Handles all business logic for adding, removing, updating, and retrieving courses.
 */
public class CourseService {
    
    private List<Course> courses;
    
    /**
     * Constructor initializing the courses list.
     */
    public CourseService() {
        this.courses = new ArrayList<>();
    }
    
    /**
     * Adds a new course to the system.
     * Automatically assigns an ID to the course.
     * 
     * @param courseName the name of the course
     * @param description the course description
     * @param durationInWeeks the duration in weeks
     * @return the newly created course with assigned ID
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courses.add(course);
        return course;
    }
    
    /**
     * Deactivates a course (soft delete - data is preserved).
     * 
     * @param courseId the ID of the course to deactivate
     * @throws EntityNotFoundException if course is not found
     */
    public void deactivateCourse(int courseId) {
        Course course = findCourseById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }
        course.setActive(false);
    }
    
    /**
     * Activates a course.
     * 
     * @param courseId the ID of the course to activate
     * @throws EntityNotFoundException if course is not found
     */
    public void activateCourse(int courseId) {
        Course course = findCourseById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }
        course.setActive(true);
    }
    
    /**
     * Updates course information.
     * Only updates non-empty fields.
     * 
     * @param courseId the ID of the course to update
     * @param courseName the new course name (null to skip update)
     * @param description the new description (null to skip update)
     * @param durationInWeeks the new duration (0 to skip update)
     * @throws EntityNotFoundException if course is not found
     */
    public void updateCourse(int courseId, String courseName, String description, int durationInWeeks) {
        Course course = findCourseById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("Course with ID " + courseId + " not found");
        }
        
        if (courseName != null && !courseName.isEmpty()) {
            course.setCourseName(courseName);
        }
        if (description != null && !description.isEmpty()) {
            course.setDescription(description);
        }
        if (durationInWeeks > 0) {
            course.setDurationInWeeks(durationInWeeks);
        }
    }
    
    /**
     * Finds a course by ID.
     * 
     * @param courseId the ID to search for
     * @return the course if found, null otherwise
     */
    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        return null;
    }
    
    /**
     * Retrieves all courses in the system.
     * 
     * @return a list of all courses
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }
    
    /**
     * Retrieves all active courses.
     * 
     * @return a list of active courses only
     */
    public List<Course> getAllActiveCourses() {
        List<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }
    
    /**
     * Finds courses by duration range.
     * 
     * @param minWeeks the minimum duration (inclusive)
     * @param maxWeeks the maximum duration (inclusive)
     * @return a list of courses within the duration range
     */
    public List<Course> findCoursesByDuration(int minWeeks, int maxWeeks) {
        List<Course> matchingCourses = new ArrayList<>();
        for (Course course : courses) {
            int duration = course.getDurationInWeeks();
            if (duration >= minWeeks && duration <= maxWeeks) {
                matchingCourses.add(course);
            }
        }
        return matchingCourses;
    }
    
    /**
     * Gets the total number of courses.
     * 
     * @return the number of courses
     */
    public int getTotalCourses() {
        return courses.size();
    }
    
    /**
     * Gets the total number of active courses.
     * 
     * @return the number of active courses
     */
    public int getTotalActiveCourses() {
        int count = 0;
        for (Course course : courses) {
            if (course.isActive()) {
                count++;
            }
        }
        return count;
    }
}
