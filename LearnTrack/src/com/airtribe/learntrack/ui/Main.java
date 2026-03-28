package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Main class - Entry point for the LearnTrack application.
 * Provides a menu-driven console UI for managing students, courses, and enrollments.
 * Demonstrates:
 * - Menu-driven console application
 * - Exception handling and input validation
 * - Control flow (loops and conditionals)
 * - Service layer integration
 * - ArrayList usage through services
 */
public class Main {
    
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;
    
    private static Scanner scanner;
    
    /**
     * Main method - Entry point of the application.
     * Initializes services and starts the main menu loop.
     * 
     * @param args command-line arguments (not used in this application)
     */
    public static void main(String[] args) {
        studentService = new StudentService();
        courseService = new CourseService();
        enrollmentService = new EnrollmentService();
        scanner = new Scanner(System.in);
        
        addSampleData();
        
        mainMenu();
        
        scanner.close();
    }
    
    /**
     * Displays and handles the main menu loop.
     * Uses a control flow loop to continuously show menu until user exits.
     */
    private static void mainMenu() {
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            
            try {
                int choice = InputValidator.parseInteger(scanner.nextLine());
                
                if (InputValidator.isValidMenuChoice(choice, 1, 4)) {
                    switch (choice) {
                        case 1:
                            studentManagementMenu();
                            break;
                        case 2:
                            courseManagementMenu();
                            break;
                        case 3:
                            enrollmentManagementMenu();
                            break;
                        case 4:
                            running = false;
                            System.out.println("\nThank you for using LearnTrack. Goodbye!");
                            break;
                    }
                } else {
                    System.out.println("\n❌ Invalid choice. Please enter a number between 1 and 4.\n");
                }
            } catch (InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage() + "\n");
            }
        }
    }
    
    /**
     * Displays the main menu options.
     */
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("         WELCOME TO LEARNTRACK");
        System.out.println("  Student & Course Management System");
        System.out.println("=".repeat(50));
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println("=".repeat(50));
        System.out.print("Choose an option: ");
    }
    
    /**
     * Displays and handles the student management submenu.
     */
    private static void studentManagementMenu() {
        boolean inStudentMenu = true;
        
        while (inStudentMenu) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("STUDENT MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Activate Student");
            System.out.println("7. Go Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Choose an option: ");
            
            try {
                int choice = InputValidator.parseInteger(scanner.nextLine());
                
                if (InputValidator.isValidMenuChoice(choice, 1, 7)) {
                    switch (choice) {
                        case 1:
                            addNewStudent();
                            break;
                        case 2:
                            viewAllStudents();
                            break;
                        case 3:
                            searchStudentById();
                            break;
                        case 4:
                            updateStudent();
                            break;
                        case 5:
                            deactivateStudent();
                            break;
                        case 6:
                            activateStudent();
                            break;
                        case 7:
                            inStudentMenu = false;
                            break;
                    }
                } else {
                    System.out.println("\n❌ Invalid choice. Please enter a number between 1 and 7.\n");
                }
            } catch (InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage() + "\n");
            }
        }
    }
    
    /**
     * Handles adding a new student.
     * Demonstrates input validation and exception handling.
     */
    private static void addNewStudent() {
        System.out.println("\n--- Add New Student ---");
        
        try {
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine().trim();
            if (!InputValidator.isValidName(firstName)) {
                System.out.println("❌ Invalid first name. Name should only contain letters and spaces.");
                return;
            }
            
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine().trim();
            if (!InputValidator.isValidName(lastName)) {
                System.out.println("Invalid last name. Name should only contain letters and spaces.");
                return;
            }
            
            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();
            if (!InputValidator.isValidEmail(email)) {
                System.out.println("Invalid email format.");
                return;
            }
            
            System.out.print("Enter batch (e.g., Batch-2024-Q1): ");
            String batch = scanner.nextLine().trim();
            if (!InputValidator.isValidBatch(batch)) {
                System.out.println("Invalid batch. Batch cannot be empty.");
                return;
            }
            
            Student student = studentService.addStudent(firstName, lastName, email, batch);
            System.out.println("\n✅ Student added successfully!");
            System.out.println("Student ID: " + student.getId());
            System.out.println("Name: " + student.getFullName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Batch: " + student.getBatch());
        } catch (Exception e) {
            System.out.println("\n Error: " + e.getMessage());
        }
    }
    
    /**
     * Displays all students in the system.
     * Demonstrates ArrayList iteration and displaying data in a formatted way.
     */
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        
        List<Student> allStudents = studentService.getAllStudents();
        
        if (allStudents.isEmpty()) {
            System.out.println(" No students found in the system.");
            return;
        }
        
        System.out.println("\nTotal Students: " + studentService.getTotalStudents());
        System.out.println("Active Students: " + studentService.getTotalActiveStudents());
        System.out.println("\n" + String.format("%-5s %-20s %-25s %-20s %-10s", "ID", "Name", "Email", "Batch", "Status"));
        System.out.println("-".repeat(85));
        
        for (Student student : allStudents) {
            String status = student.isActive() ? "ACTIVE" : "INACTIVE";
            System.out.println(String.format("%-5d %-20s %-25s %-20s %-10s", 
                student.getId(), 
                student.getFullName(), 
                student.getEmail(), 
                student.getBatch(), 
                status));
        }
    }
    
    /**
     * Searches for a student by ID.
     * Demonstrates exception handling when entity is not found.
     */
    private static void searchStudentById() {
        System.out.println("\n--- Search Student ---");
        
        try {
            System.out.print("Enter student ID: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student with ID " + studentId + " not found");
            }
            
            System.out.println("\n✅ Student Found:");
            System.out.println(student.getDisplayName());
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Status: " + (student.isActive() ? "ACTIVE" : "INACTIVE"));
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Updates an existing student's information.
     */
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        
        try {
            System.out.print("Enter student ID to update: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student with ID " + studentId + " not found");
            }
            
            System.out.println("Found: " + student.getFullName());
            System.out.println("Press Enter to skip a field.");
            
            System.out.print("Enter new first name: ");
            String firstName = scanner.nextLine().trim();
            
            System.out.print("Enter new last name: ");
            String lastName = scanner.nextLine().trim();
            
            System.out.print("Enter new email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Enter new batch: ");
            String batch = scanner.nextLine().trim();
            
            studentService.updateStudent(studentId, firstName, lastName, email, batch);
            System.out.println("\n✅ Student updated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Deactivates a student.
     */
    private static void deactivateStudent() {
        System.out.println("\n--- Deactivate Student ---");
        
        try {
            System.out.print("Enter student ID to deactivate: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            studentService.deactivateStudent(studentId);
            System.out.println("\n✅ Student deactivated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Activates a deactivated student.
     */
    private static void activateStudent() {
        System.out.println("\n--- Activate Student ---");
        
        try {
            System.out.print("Enter student ID to activate: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            studentService.activateStudent(studentId);
            System.out.println("\n✅ Student activated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Displays and handles the course management submenu.
     */
    private static void courseManagementMenu() {
        boolean inCourseMenu = true;
        
        while (inCourseMenu) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("COURSE MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Activate Course");
            System.out.println("7. Go Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Choose an option: ");
            
            try {
                int choice = InputValidator.parseInteger(scanner.nextLine());
                
                if (InputValidator.isValidMenuChoice(choice, 1, 7)) {
                    switch (choice) {
                        case 1:
                            addNewCourse();
                            break;
                        case 2:
                            viewAllCourses();
                            break;
                        case 3:
                            searchCourseById();
                            break;
                        case 4:
                            updateCourse();
                            break;
                        case 5:
                            deactivateCourse();
                            break;
                        case 6:
                            activateCourse();
                            break;
                        case 7:
                            inCourseMenu = false;
                            break;
                    }
                } else {
                    System.out.println("\n❌ Invalid choice. Please enter a number between 1 and 7.\n");
                }
            } catch (InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage() + "\n");
            }
        }
    }
    
    /**
     * Adds a new course to the system.
     */
    private static void addNewCourse() {
        System.out.println("\n--- Add New Course ---");
        
        try {
            System.out.print("Enter course name: ");
            String courseName = scanner.nextLine().trim();
            if (!InputValidator.isValidCourseName(courseName)) {
                System.out.println("❌ Invalid course name. Course name cannot be empty.");
                return;
            }
            
            System.out.print("Enter course description: ");
            String description = scanner.nextLine().trim();
            if (!InputValidator.isValidDescription(description)) {
                System.out.println("❌ Invalid description. Description cannot be empty.");
                return;
            }
            
            System.out.print("Enter duration (in weeks): ");
            int duration = InputValidator.parseInteger(scanner.nextLine());
            if (!InputValidator.isValidDuration(duration)) {
                System.out.println("❌ Invalid duration. Duration must be greater than 0.");
                return;
            }
            
            Course course = courseService.addCourse(courseName, description, duration);
            System.out.println("\n✅ Course added successfully!");
            System.out.println("Course ID: " + course.getId());
            System.out.println("Name: " + course.getCourseName());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
        } catch (Exception e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Displays all courses in the system.
     */
    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        
        List<Course> allCourses = courseService.getAllCourses();
        
        if (allCourses.isEmpty()) {
            System.out.println("❌ No courses found in the system.");
            return;
        }
        
        System.out.println("\nTotal Courses: " + courseService.getTotalCourses());
        System.out.println("Active Courses: " + courseService.getTotalActiveCourses());
        System.out.println("\n" + String.format("%-5s %-30s %-20s %-10s", "ID", "Course Name", "Duration (weeks)", "Status"));
        System.out.println("-".repeat(70));
        
        for (Course course : allCourses) {
            String status = course.isActive() ? "ACTIVE" : "INACTIVE";
            System.out.println(String.format("%-5d %-30s %-20d %-10s", 
                course.getId(), 
                course.getCourseName(), 
                course.getDurationInWeeks(), 
                status));
        }
    }
    
    /**
     * Searches for a course by ID.
     */
    private static void searchCourseById() {
        System.out.println("\n--- Search Course ---");
        
        try {
            System.out.print("Enter course ID: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course with ID " + courseId + " not found");
            }
            
            System.out.println("\n✅ Course Found:");
            System.out.println("Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
            System.out.println("Status: " + (course.isActive() ? "ACTIVE" : "INACTIVE"));
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Updates an existing course's information.
     */
    private static void updateCourse() {
        System.out.println("\n--- Update Course ---");
        
        try {
            System.out.print("Enter course ID to update: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course with ID " + courseId + " not found");
            }
            
            System.out.println("Found: " + course.getCourseName());
            System.out.println("Press Enter to skip a field.");
            
            System.out.print("Enter new course name: ");
            String courseName = scanner.nextLine().trim();
            
            System.out.print("Enter new description: ");
            String description = scanner.nextLine().trim();
            
            System.out.print("Enter new duration (in weeks, 0 to skip): ");
            String durationStr = scanner.nextLine().trim();
            int duration = durationStr.isEmpty() ? 0 : InputValidator.parseInteger(durationStr);
            
            courseService.updateCourse(courseId, courseName, description, duration);
            System.out.println("\n✅ Course updated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Deactivates a course.
     */
    private static void deactivateCourse() {
        System.out.println("\n--- Deactivate Course ---");
        
        try {
            System.out.print("Enter course ID to deactivate: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            courseService.deactivateCourse(courseId);
            System.out.println("\n✅ Course deactivated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Activates a deactivated course.
     */
    private static void activateCourse() {
        System.out.println("\n--- Activate Course ---");
        
        try {
            System.out.print("Enter course ID to activate: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            courseService.activateCourse(courseId);
            System.out.println("\n✅ Course activated successfully!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Displays and handles the enrollment management submenu.
     */
    private static void enrollmentManagementMenu() {
        boolean inEnrollmentMenu = true;
        
        while (inEnrollmentMenu) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("ENROLLMENT MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Enrollments by Student");
            System.out.println("4. View Enrollments by Course");
            System.out.println("5. Mark Enrollment as Completed");
            System.out.println("6. Cancel Enrollment");
            System.out.println("7. Go Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Choose an option: ");
            
            try {
                int choice = InputValidator.parseInteger(scanner.nextLine());
                
                if (InputValidator.isValidMenuChoice(choice, 1, 7)) {
                    switch (choice) {
                        case 1:
                            enrollStudent();
                            break;
                        case 2:
                            viewAllEnrollments();
                            break;
                        case 3:
                            viewEnrollmentsByStudent();
                            break;
                        case 4:
                            viewEnrollmentsByCourse();
                            break;
                        case 5:
                            completeEnrollment();
                            break;
                        case 6:
                            cancelEnrollment();
                            break;
                        case 7:
                            inEnrollmentMenu = false;
                            break;
                    }
                } else {
                    System.out.println("\n❌ Invalid choice. Please enter a number between 1 and 7.\n");
                }
            } catch (InvalidInputException e) {
                System.out.println("\n❌ " + e.getMessage() + "\n");
            }
        }
    }
    
    /**
     * Enrolls a student in a course.
     */
    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");
        
        try {
            System.out.print("Enter student ID: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student with ID " + studentId + " not found");
            }
            
            System.out.print("Enter course ID: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course with ID " + courseId + " not found");
            }
            
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("\n✅ Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Student: " + student.getFullName());
            System.out.println("Course: " + course.getCourseName());
            System.out.println("Status: " + enrollment.getStatus());
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Displays all enrollments in the system.
     */
    private static void viewAllEnrollments() {
        System.out.println("\n--- All Enrollments ---");
        
        List<Enrollment> allEnrollments = enrollmentService.getAllEnrollments();
        
        if (allEnrollments.isEmpty()) {
            System.out.println("❌ No enrollments found in the system.");
            return;
        }
        
        System.out.println("\nTotal Enrollments: " + enrollmentService.getTotalEnrollments());
        System.out.println("Active Enrollments: " + enrollmentService.getTotalActiveEnrollments());
        System.out.println("\n" + String.format("%-5s %-12s %-12s %-15s %-15s", "ID", "Student ID", "Course ID", "Status", "Date"));
        System.out.println("-".repeat(65));
        
        for (Enrollment enrollment : allEnrollments) {
            System.out.println(String.format("%-5d %-12d %-12d %-15s %-15s", 
                enrollment.getId(), 
                enrollment.getStudentId(), 
                enrollment.getCourseId(), 
                enrollment.getStatus(), 
                enrollment.getEnrollmentDate()));
        }
    }
    
    /**
     * Shows enrollments for a specific student.
     */
    private static void viewEnrollmentsByStudent() {
        System.out.println("\n--- Enrollments by Student ---");
        
        try {
            System.out.print("Enter student ID: ");
            int studentId = InputValidator.parseInteger(scanner.nextLine());
            
            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student with ID " + studentId + " not found");
            }
            
            List<Enrollment> studentEnrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            
            if (studentEnrollments.isEmpty()) {
                System.out.println("\n❌ No enrollments found for this student.");
                return;
            }
            
            System.out.println("\n✅ Enrollments for " + student.getFullName() + ":");
            System.out.println("\n" + String.format("%-5s %-30s %-15s %-15s", "Enr ID", "Course", "Status", "Date"));
            System.out.println("-".repeat(70));
            
            for (Enrollment enrollment : studentEnrollments) {
                Course course = courseService.findCourseById(enrollment.getCourseId());
                String courseName = course != null ? course.getCourseName() : "Unknown";
                System.out.println(String.format("%-5d %-30s %-15s %-15s", 
                    enrollment.getId(), 
                    courseName, 
                    enrollment.getStatus(), 
                    enrollment.getEnrollmentDate()));
            }
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Shows enrollments for a specific course.
     */
    private static void viewEnrollmentsByCourse() {
        System.out.println("\n--- Enrollments by Course ---");
        
        try {
            System.out.print("Enter course ID: ");
            int courseId = InputValidator.parseInteger(scanner.nextLine());
            
            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course with ID " + courseId + " not found");
            }
            
            List<Enrollment> courseEnrollments = enrollmentService.getEnrollmentsByCourse(courseId);
            
            if (courseEnrollments.isEmpty()) {
                System.out.println("\n❌ No enrollments found for this course.");
                return;
            }
            
            System.out.println("\n✅ Enrollments for " + course.getCourseName() + ":");
            System.out.println("Total: " + courseEnrollments.size() + " students");
            System.out.println("\n" + String.format("%-5s %-20s %-15s %-15s", "Enr ID", "Student", "Status", "Date"));
            System.out.println("-".repeat(70));
            
            for (Enrollment enrollment : courseEnrollments) {
                Student student = studentService.findStudentById(enrollment.getStudentId());
                String studentName = student != null ? student.getFullName() : "Unknown";
                System.out.println(String.format("%-5d %-20s %-15s %-15s", 
                    enrollment.getId(), 
                    studentName, 
                    enrollment.getStatus(), 
                    enrollment.getEnrollmentDate()));
            }
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Marks an enrollment as completed.
     */
    private static void completeEnrollment() {
        System.out.println("\n--- Complete Enrollment ---");
        
        try {
            System.out.print("Enter enrollment ID: ");
            int enrollmentId = InputValidator.parseInteger(scanner.nextLine());
            
            enrollmentService.completeEnrollment(enrollmentId);
            System.out.println("\n✅ Enrollment marked as completed!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Cancels an enrollment.
     */
    private static void cancelEnrollment() {
        System.out.println("\n--- Cancel Enrollment ---");
        
        try {
            System.out.print("Enter enrollment ID: ");
            int enrollmentId = InputValidator.parseInteger(scanner.nextLine());
            
            enrollmentService.cancelEnrollment(enrollmentId);
            System.out.println("\n✅ Enrollment cancelled!");
        } catch (InvalidInputException | EntityNotFoundException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
    
    /**
     * Adds sample data to the system for testing purposes.
     * Demonstrates the use of all services to populate initial data.
     */
    private static void addSampleData() {
        // Add sample students
        studentService.addStudent("Raj", "Kumar", "raj.kumar@example.com", "Batch-2024-Q1");
        studentService.addStudent("Priya", "Singh", "priya.singh@example.com", "Batch-2024-Q1");
        studentService.addStudent("Arjun", "Patel", "arjun.patel@example.com", "Batch-2024-Q2");
        studentService.addStudent("Neha", "Gupta", "neha.gupta@example.com", "Batch-2024-Q2");
        
        // Add sample courses
        courseService.addCourse("Core Java Basics", "Learn Java fundamentals including OOP concepts", 8);
        courseService.addCourse("Advanced Java", "Deep dive into advanced Java concepts", 12);
        courseService.addCourse("Web Development", "Build web applications using Java", 10);
        courseService.addCourse("Database Design", "Learn SQL and database design patterns", 6);
        
        // Add sample enrollments
        enrollmentService.enrollStudent(1, 1);
        enrollmentService.enrollStudent(1, 2);
        enrollmentService.enrollStudent(2, 1);
        enrollmentService.enrollStudent(3, 3);
        enrollmentService.enrollStudent(4, 2);
    }
}
