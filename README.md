# LearnTrack - Student & Course Management System

A console-based Java application for managing students, courses, and enrollments. Built using **Core Java** to practice fundamental OOP concepts without relying on frameworks or advanced libraries.

## 📋 Project Overview

LearnTrack is an educational project designed to teach:

- **Java Basics**: Variables, data types, control flow
- **OOP Principles**: Encapsulation, inheritance, polymorphism
- **Collections**: ArrayList for dynamic data storage
- **Exception Handling**: Custom exceptions and try-catch blocks
- **Clean Code**: Modular design with separation of concerns (Entity → Service → UI)

### Key Features

✅ **Student Management**: Add, view, search, update, and deactivate students  
✅ **Course Management**: Create courses, manage course status  
✅ **Enrollment System**: Enroll students in courses, track enrollment status  
✅ **Menu-Driven UI**: Intuitive console interface  
✅ **Input Validation**: Robust validation for all user inputs  
✅ **Exception Handling**: Graceful error handling with custom exceptions

---

## 🏗️ Project Architecture

### Package Structure

```
com.airtribe.learntrack/
├── entity/
│   ├── Person.java           (Base class with id, firstName, lastName, email)
│   ├── Student.java          (Extends Person, adds batch, active status)
│   ├── Course.java           (Course details: name, description, duration)
│   └── Enrollment.java       (Links students to courses with status tracking)
├── service/
│   ├── StudentService.java   (Business logic for student management)
│   ├── CourseService.java    (Business logic for course management)
│   └── EnrollmentService.java (Business logic for enrollments)
├── exception/
│   ├── EntityNotFoundException.java   (Thrown when entity is not found)
│   └── InvalidInputException.java     (Thrown for invalid user input)
├── util/
│   ├── IdGenerator.java      (Static ID generation for all entities)
│   └── InputValidator.java   (Input validation utilities)
└── ui/
    └── Main.java             (Menu-driven console application)
```

### Class Diagram

```
                            ┌─────────┐
                            │ Person  │
                            ├─────────┤
                            │ -id     │
                            │ -name   │
                            │ -email  │
                            └────┬────┘
                                 │ extends
                            ┌────▼────────┐
                            │  Student    │
                            ├─────────────┤
                            │ -batch      │
                            │ -active     │
                            └─────────────┘

    ┌──────────────┐         ┌──────────────┐        ┌────────────┐
    │  ^Course^    │         │^Enrollment^  │        │StudentSvce │
    ├──────────────┤         ├──────────────┤        ├────────────┤
    │ -id          │         │ -id          │        │-students[] │
    │ -name        │◄────────│ -studentId   │        │+add()      │
    │ -description │         │ -courseId    │    ┌───►+remove()   │
    │ -duration    │         │ -status      │    │   │+find()     │
    │ -active      │         │ -date        │    │   └────────────┘
    └──────────────┘         └──────────────┘    │
                                                 │    ┌────────────┐
                                                 │    │CourseSvce  │
                                                 │    ├────────────┤
                                                 │    │-courses[]  │
                                                 │    │+add()      │
                                                 │    │+remove()   │
                                                 │    │+find()     │
                                                 │    └────────────┘
                                                 │
                                                 │    ┌────────────┐
                                                 └──► │EnrollSvce  │
                                                      ├────────────┤
                                                      │-enroll[]   │
                                                      │+enroll()   │
                                                      │+cancel()   │
                                                      │+find()     │
                                                      └────────────┘
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 17** or higher installed
- Command line / Terminal / IDE (IntelliJ, Eclipse, VS Code)

### Compilation

Navigate to the project root and compile:

```bash
cd LearnTrack

# On Windows
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\ui\*.java

# On Mac/Linux
javac -d bin src/com/airtribe/learntrack/entity/*.java src/com/airtribe/learntrack/exception/*.java src/com/airtribe/learntrack/util/*.java src/com/airtribe/learntrack/service/*.java src/com/airtribe/learntrack/ui/*.java
```

### Running the Application

```bash
# On Windows
java -cp bin com.airtribe.learntrack.ui.Main

# On Mac/Linux
java -cp bin com.airtribe.learntrack.ui.Main
```

### Using an IDE

1. Open the `LearnTrack` folder in your IDE
2. Mark the `src` folder as source root
3. Right-click on `Main.java` and select **Run**

---

## 📚 Usage Guide

The application starts with an interactive menu. Sample data is pre-loaded for testing.

### Main Menu

```
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
```

### Student Management

- **Add New Student**: Create a new student with name, email, batch
- **View All Students**: List all students with status
- **Search by ID**: Find a specific student
- **Update Student**: Modify student information
- **Deactivate/Activate**: Soft-delete or reactivate students

### Course Management

- **Add New Course**: Create a course with name, description, duration
- **View All Courses**: List all courses with their status
- **Search by ID**: Find a specific course
- **Update Course**: Modify course information
- **Deactivate/Activate**: Toggle course availability

### Enrollment Management

- **Enroll Student**: Link a student to a course
- **View Enrollments**: List by student, course, or all
- **Mark Completed**: Mark an enrollment as completed
- **Cancel Enrollment**: Cancel a student's enrollment

---

## 🎯 OOP Concepts Demonstrated

### 1. **Encapsulation**

- Private fields with public getters/setters in all entity classes
- Data validation in setters

### 2. **Inheritance**

- `Student` extends `Person` base class
- Use of `super()` in constructors
- Method overriding: `getDisplayName()` in Student

### 3. **Polymorphism**

- `getDisplayName()` method shows different behavior in Person vs Student

### 4. **Static Members**

- `IdGenerator` uses static fields and methods for ID generation
- Static methods in `InputValidator` for reusable validation logic

### 5. **Exception Handling**

- Custom exceptions: `EntityNotFoundException`, `InvalidInputException`
- Try-catch blocks throughout the application
- Graceful error messages to users

### 6. **Collections**

- `ArrayList` in all service classes for storing entities
- Iteration through lists for searching and filtering

### 7. **Constructor Overloading**

- `Student` has multiple constructors with different parameters
- `Course` and `Enrollment` also demonstrate overloading

---

## 📊 Design Decisions

### Why ArrayList instead of Arrays?

- **Dynamic size**: ArrayList can grow/shrink at runtime
- **Rich API**: Built-in methods for add, remove, search
- **Type safety**: Generics provide compile-time type checking
- See [Design_Notes.md](docs/Design_Notes.md) for detailed explanation

### Why Service Layer?

- Separation of concerns: UI doesn't directly manipulate entities
- Business logic is reusable and testable
- Easier future migration to databases or external APIs

### Why Custom Exceptions?

- Domain-specific error handling
- Clear error messages for different failure scenarios
- Demonstrates exception handling best practices

---

## 📝 Sample Data

The application comes with pre-loaded sample data:

- **4 Students**: Raj, Priya, Arjun, Neha (in Batch-2024-Q1 and Q2)
- **4 Courses**: Core Java, Advanced Java, Web Development, Database Design
- **5 Enrollments**: Various students enrolled in different courses

This allows you to immediately test all features without manual setup.

---

## 🧪 Testing Tips

1. **Test validation**: Try entering invalid data (empty names, wrong email format)
2. **Test not found**: Search for non-existent IDs
3. **Test status changes**: Deactivate/activate students and courses
4. **Test enrollments**: Enroll students and track their courses
5. **View reports**: Check total active vs inactive counts

---

## 📚 Learning Resources

### Included Documentation

- [Setup_Instructions.md](docs/Setup_Instructions.md) - Detailed JDK setup and compilation
- [JVM_Basics.md](docs/JVM_Basics.md) - Understanding JVM, bytecode, and WORA
- [Design_Notes.md](docs/Design_Notes.md) - Design decisions and OOP explanations

### Code Quality

- Well-documented with Javadoc comments
- Clear method names following Java conventions
- Logical separation of concerns
- Input validation and error handling throughout

---

## 🤝 Contributing & Next Steps

### Potential Enhancements

- [ ] File-based persistence (save/load data)
- [ ] Grade tracking within enrollments
- [ ] Date validation utilities
- [ ] Course prerequisites
- [ ] Student attendance tracking
- [ ] Export reports (CSV/PDF)
- [ ] Login system with user roles

### For Learning

- Try adding a `Trainer` class extending `Person`
- Implement file I/O to persist data
- Add search filters (by batch, duration, status)
- Create unit tests using JUnit

---

## 📄 Project Structure at a Glance

```
LearnTrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/        → Data models (Student, Course, Enrollment, Person)
│       ├── service/       → Business logic (StudentService, CourseService, etc.)
│       ├── exception/     → Custom exceptions
│       ├── util/          → Utilities (IdGenerator, InputValidator)
│       └── ui/            → User interface (Main.java with menu)
├── bin/                   → Compiled .class files (created after compilation)
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   ├── Design_Notes.md
│   └── class-diagram.png
└── README.md
```

---

## 📞 Troubleshooting

**Q: "Cannot find symbol" error during compilation**  
A: Ensure all source files are in the correct package structure and you're compiling all packages together.

**Q: "ClassNotFoundException" when running**  
A: Make sure you're using `-cp bin` and the correct main class path: `com.airtribe.learntrack.ui.Main`

**Q: Student/Course ID not incrementing properly**  
A: The `IdGenerator` uses static counters. They persist only for the current session (in-memory).

---

## 📜 License & Credits

This is an educational project created for learning Java fundamentals.

---

## Summary

LearnTrack demonstrates a full Java application with:

- ✅ Object-oriented design with inheritance and polymorphism
- ✅ Encapsulation through private fields and getters/setters
- ✅ Exception handling with custom exceptions
- ✅ ArrayList for dynamic data management
- ✅ Menu-driven console UI with input validation
- ✅ Clean code with separation of concerns
- ✅ Comprehensive documentation
