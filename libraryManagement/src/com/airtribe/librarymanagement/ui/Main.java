package com.airtribe.librarymanagement.ui;

import com.airtribe.librarymanagement.entity.Book;
import com.airtribe.librarymanagement.entity.Patron;
import com.airtribe.librarymanagement.exception.EntityNotFoundException;
import com.airtribe.librarymanagement.exception.InvalidInputException;
import com.airtribe.librarymanagement.service.BookService;
import com.airtribe.librarymanagement.service.LendingService;
import com.airtribe.librarymanagement.service.PatronService;
import com.airtribe.librarymanagement.service.ReservationService;
import com.airtribe.librarymanagement.strategy.AuthorSearchStrategy;
import com.airtribe.librarymanagement.strategy.GeneralSearchStrategy;
import com.airtribe.librarymanagement.strategy.IsbnSearchStrategy;
import com.airtribe.librarymanagement.strategy.TitleSearchStrategy;
import com.airtribe.librarymanagement.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static BookService bookService = new BookService();
    private static PatronService patronService = new PatronService();
    private static LendingService lendingService = new LendingService(bookService, patronService);
    private static ReservationService reservationService = new ReservationService(bookService, patronService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Library Management System!");

        while (true) {
            showMenu();
            int choice = getMenuChoice();
            try {
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        updateBook();
                        break;
                    case 4:
                        searchBooks();
                        break;
                    case 5:
                        addPatron();
                        break;
                    case 6:
                        updatePatron();
                        break;
                    case 7:
                        checkoutBook();
                        break;
                    case 8:
                        returnBook();
                        break;
                    case 9:
                        viewInventory();
                        break;
                    case 10:
                        viewPatrons();
                        break;
                    case 11:
                        setSearchStrategy();
                        break;
                    case 12:
                        reserveBook();
                        break;
                    case 13:
                        cancelReservation();
                        break;
                    case 0:
                        System.out.println("Exiting the system. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Library Management System Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Update Book");
        System.out.println("4. Search Books");
        System.out.println("5. Add Patron");
        System.out.println("6. Update Patron");
        System.out.println("7. Checkout Book");
        System.out.println("8. Return Book");
        System.out.println("9. View Inventory");
        System.out.println("10. View Patrons");
        System.out.println("11. Set Search Strategy");
        System.out.println("12. Reserve Book");
        System.out.println("13. Cancel Reservation");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getMenuChoice() {
        try {
            return InputValidator.parseInteger(scanner.nextLine());
        } catch (InvalidInputException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    private static void addBook() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter publication year: ");
        int year = InputValidator.parseInteger(scanner.nextLine());

        try {
            Book book = bookService.addBook(title, author, isbn, year);
            System.out.println("Book added successfully: " + book);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeBook() {
        System.out.print("Enter ISBN of the book to remove: ");
        String isbn = scanner.nextLine();
        try {
            bookService.removeBook(isbn);
            System.out.println("Book removed successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateBook() {
        System.out.print("Enter ISBN of the book to update: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter new title: ");
        String title = scanner.nextLine();
        System.out.print("Enter new author: ");
        String author = scanner.nextLine();
        System.out.print("Enter new publication year: ");
        int year = InputValidator.parseInteger(scanner.nextLine());

        try {
            Book book = bookService.updateBook(isbn, title, author, year);
            System.out.println("Book updated successfully: " + book);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBooks() {
        System.out.print("Enter search query: ");
        String query = scanner.nextLine();
        List<Book> results = bookService.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("Search results:");
            results.forEach(System.out::println);
        }
    }

    private static void addPatron() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        try {
            Patron patron = patronService.addPatron(name, email);
            System.out.println("Patron added successfully: " + patron);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updatePatron() {
        System.out.print("Enter patron ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        try {
            Patron patron = patronService.updatePatron(id, name, email);
            System.out.println("Patron updated successfully: " + patron);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkoutBook() {
        System.out.print("Enter patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine();

        try {
            lendingService.checkoutBook(patronId, isbn);
            System.out.println("Book checked out successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.print("Enter patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine();

        try {
            lendingService.returnBook(patronId, isbn);
            System.out.println("Book returned successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewInventory() {
        List<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in inventory.");
        } else {
            System.out.println("Inventory:");
            books.forEach(System.out::println);
        }
    }

    private static void viewPatrons() {
        List<Patron> patrons = patronService.getAllPatrons();
        if (patrons.isEmpty()) {
            System.out.println("No patrons registered.");
        } else {
            System.out.println("Patrons:");
            patrons.forEach(System.out::println);
        }
    }

    private static void reserveBook() {
        System.out.print("Enter patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine();

        try {
            reservationService.reserveBook(patronId, isbn);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelReservation() {
        System.out.print("Enter patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine();

        try {
            reservationService.cancelReservation(patronId, isbn);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void setSearchStrategy() {
        System.out.println("Select search strategy:");
        System.out.println("1. General (title, author, ISBN)");
        System.out.println("2. Title only");
        System.out.println("3. Author only");
        System.out.println("4. ISBN only");
        System.out.print("Enter choice: ");
        int choice = getMenuChoice();
        switch (choice) {
            case 1:
                bookService.setSearchStrategy(new GeneralSearchStrategy());
                System.out.println("Search strategy set to General.");
                break;
            case 2:
                bookService.setSearchStrategy(new TitleSearchStrategy());
                System.out.println("Search strategy set to Title.");
                break;
            case 3:
                bookService.setSearchStrategy(new AuthorSearchStrategy());
                System.out.println("Search strategy set to Author.");
                break;
            case 4:
                bookService.setSearchStrategy(new IsbnSearchStrategy());
                System.out.println("Search strategy set to ISBN.");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}