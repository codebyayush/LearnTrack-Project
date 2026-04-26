package com.airtribe.librarymanagement.service;

import com.airtribe.librarymanagement.entity.Book;
import com.airtribe.librarymanagement.entity.Patron;
import com.airtribe.librarymanagement.exception.EntityNotFoundException;
import com.airtribe.librarymanagement.exception.InvalidInputException;

import java.util.logging.Logger;

/**
 * Service class for managing lending operations.
 * Handles book checkout and return.
 */
public class LendingService {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());
    private BookService bookService;
    private PatronService patronService;
    private ReservationService reservationService;

    public LendingService(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
        this.reservationService = new ReservationService(bookService, patronService);
    }

    public LendingService(BookService bookService, PatronService patronService, ReservationService reservationService) {
        this.bookService = bookService;
        this.patronService = patronService;
        this.reservationService = reservationService;
    }

    /**
     * Checks out a book to a patron.
     *
     * @param patronId the ID of the patron
     * @param isbn the ISBN of the book
     * @throws EntityNotFoundException if patron or book not found
     * @throws InvalidInputException if book not available
     */
    public void checkoutBook(String patronId, String isbn) throws EntityNotFoundException, InvalidInputException {
        Patron patron = patronService.findPatronById(patronId);
        Book book = bookService.findBookByIsbn(isbn);
        if (!book.isAvailable()) {
            throw new InvalidInputException("Book is not available for checkout.");
        }
        book.setAvailable(false);
        patron.getCurrentBorrows().add(book);
        logger.info("Book checked out: " + book + " to " + patron);
    }

    /**
     * Returns a book from a patron.
     *
     * @param patronId the ID of the patron
     * @param isbn the ISBN of the book
     * @throws EntityNotFoundException if patron or book not found
     * @throws InvalidInputException if book not borrowed by patron
     */
    public void returnBook(String patronId, String isbn) throws EntityNotFoundException, InvalidInputException {
        Patron patron = patronService.findPatronById(patronId);
        Book book = bookService.findBookByIsbn(isbn);
        if (book.isAvailable() || !patron.getCurrentBorrows().contains(book)) {
            throw new InvalidInputException("Book is not borrowed by this patron.");
        }
        book.setAvailable(true);
        patron.getCurrentBorrows().remove(book);
        patron.getBorrowingHistory().add(book);
        logger.info("Book returned: " + book + " by " + patron);

        // Notify reservations
        reservationService.onBookAvailable(isbn);
    }
}