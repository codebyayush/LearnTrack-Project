# Library Management System

A Java-based Library Management System that demonstrates Object-Oriented Programming (OOP) principles, SOLID design principles, and design patterns.

## Features

### Book Management

- Add, remove, and update books in the inventory
- Search books by title, author, or ISBN
- Track book availability

### Patron Management

- Add new patrons and update their information
- Track borrowing history

### Lending Process

- Checkout and return books
- Inventory management for available and borrowed books

### Reservation System

- Reserve books that are currently checked out
- Automatic notifications when reserved books become available
- Cancel reservations

## Design Patterns Used

1. **Factory Pattern**: Used in `BookFactory` for creating `Book` instances with validation.
2. **Strategy Pattern**: Implemented for flexible book searching with different strategies (General, Title, Author, ISBN).
3. **Observer Pattern**: Used in the reservation system to notify patrons when books become available.

## SOLID Principles

- **Single Responsibility**: Each class has a single responsibility (e.g., `BookService` for book operations).
- **Open/Closed**: Classes are open for extension (e.g., new search strategies) but closed for modification.
- **Liskov Substitution**: Subclasses can replace base classes without issues.
- **Interface Segregation**: Interfaces are specific (e.g., `SearchStrategy`).
- **Dependency Inversion**: High-level modules depend on abstractions.

## Project Structure

```
src/
├── com/
│   └── airtribe/
│       └── librarymanagement/
│           ├── entity/
│           │   ├── Book.java
│           │   └── Patron.java
│           ├── exception/
│           │   ├── EntityNotFoundException.java
│           │   └── InvalidInputException.java
│           ├── factory/
│           │   └── BookFactory.java
│           ├── observer/
│           │   └── BookAvailableObserver.java
│           ├── service/
│           │   ├── BookService.java
│           │   ├── PatronService.java
│           │   ├── LendingService.java
│           │   └── ReservationService.java
│           ├── strategy/
│           │   ├── SearchStrategy.java
│           │   ├── GeneralSearchStrategy.java
│           │   ├── TitleSearchStrategy.java
│           │   ├── AuthorSearchStrategy.java
│           │   └── IsbnSearchStrategy.java
│           ├── ui/
│           │   └── Main.java
│           └── util/
│               ├── IdGenerator.java
│               └── InputValidator.java
```

## How to Run

1. Compile the Java files:

   ```
   javac -d . src/com/airtribe/librarymanagement/**/*.java
   ```

2. Run the application:
   ```
   java com.airtribe.librarymanagement.ui.Main
   ```

## Usage

The system provides a console-based menu for:

- Managing books and patrons
- Handling book checkouts and returns
- Searching the inventory
- Setting search strategies

## Logging

The system uses Java's built-in logging framework to log important events and errors.

## Future Enhancements

- Multi-branch support
- Reservation system
- Recommendation system
- Persistence with databases
