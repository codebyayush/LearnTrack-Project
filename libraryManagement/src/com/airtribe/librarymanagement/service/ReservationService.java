package com.airtribe.librarymanagement.service;

import com.airtribe.librarymanagement.entity.Book;
import com.airtribe.librarymanagement.entity.Patron;
import com.airtribe.librarymanagement.exception.EntityNotFoundException;
import com.airtribe.librarymanagement.exception.InvalidInputException;
import com.airtribe.librarymanagement.observer.BookAvailableObserver;

import java.util.*;

/**
 * Service class for managing book reservations.
 * Implements the Observer pattern for notifications.
 */
public class ReservationService implements BookAvailableObserver {
    private Map<String, List<Patron>> reservations; // ISBN -> list of patrons waiting
    private BookService bookService;
    private PatronService patronService;

    public ReservationService(BookService bookService, PatronService patronService) {
        this.reservations = new HashMap<>();
        this.bookService = bookService;
        this.patronService = patronService;
    }

    /**
     * Reserves a book for a patron.
     *
     * @param patronId the ID of the patron
     * @param isbn the ISBN of the book
     * @throws EntityNotFoundException if patron or book not found
     * @throws InvalidInputException if book is available
     */
    public void reserveBook(String patronId, String isbn) throws EntityNotFoundException, InvalidInputException {
        Patron patron = patronService.findPatronById(patronId);
        Book book = bookService.findBookByIsbn(isbn);
        if (book.isAvailable()) {
            throw new InvalidInputException("Book is currently available. No need to reserve.");
        }
        reservations.computeIfAbsent(isbn, k -> new ArrayList<>()).add(patron);
        System.out.println("Book reserved for patron: " + patron.getName());
    }

    /**
     * Cancels a reservation for a patron.
     *
     * @param patronId the ID of the patron
     * @param isbn the ISBN of the book
     * @throws EntityNotFoundException if patron or book not found
     */
    public void cancelReservation(String patronId, String isbn) throws EntityNotFoundException {
        Patron patron = patronService.findPatronById(patronId);
        bookService.findBookByIsbn(isbn); // validate book exists
        List<Patron> patrons = reservations.get(isbn);
        if (patrons != null) {
            patrons.remove(patron);
            if (patrons.isEmpty()) {
                reservations.remove(isbn);
            }
        }
        System.out.println("Reservation cancelled for patron: " + patron.getName());
    }

    /**
     * Notifies patrons when a book becomes available.
     *
     * @param isbn the ISBN of the available book
     */
    @Override
    public void onBookAvailable(String isbn) {
        List<Patron> patrons = reservations.remove(isbn);
        if (patrons != null) {
            for (Patron patron : patrons) {
                System.out.println("Notification: Book " + isbn + " is now available for " + patron.getName());
            }
        }
    }

    /**
     * Gets the reservation queue for a book.
     *
     * @param isbn the ISBN
     * @return list of patrons in queue
     */
    public List<Patron> getReservationQueue(String isbn) {
        return reservations.getOrDefault(isbn, new ArrayList<>());
    }
}