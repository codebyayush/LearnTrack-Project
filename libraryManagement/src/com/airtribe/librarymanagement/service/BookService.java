package com.airtribe.librarymanagement.service;

import com.airtribe.librarymanagement.entity.Book;
import com.airtribe.librarymanagement.exception.EntityNotFoundException;
import com.airtribe.librarymanagement.exception.InvalidInputException;
import com.airtribe.librarymanagement.factory.BookFactory;
import com.airtribe.librarymanagement.strategy.GeneralSearchStrategy;
import com.airtribe.librarymanagement.strategy.SearchStrategy;
import com.airtribe.librarymanagement.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Service class for managing book operations.
 * Handles adding, removing, updating, and searching books.
 */
public class BookService {
    private static final Logger logger = Logger.getLogger(BookService.class.getName());
    private List<Book> books;
    private SearchStrategy searchStrategy;

    public BookService() {
        this.books = new ArrayList<>();
        this.searchStrategy = new GeneralSearchStrategy();
    }

    /**
     * Sets the search strategy.
     *
     * @param searchStrategy the search strategy to use
     */
    public void setSearchStrategy(SearchStrategy searchStrategy) {
        this.searchStrategy = searchStrategy;
    }

    /**
     * Adds a new book to the inventory.
     *
     * @param title the title of the book
     * @param author the author of the book
     * @param isbn the ISBN of the book
     * @param publicationYear the publication year
     * @return the added book
     * @throws InvalidInputException if input is invalid
     */
    public Book addBook(String title, String author, String isbn, int publicationYear) throws InvalidInputException {
        if (books.stream().anyMatch(b -> b.getIsbn().equals(isbn))) {
            throw new InvalidInputException("Book with this ISBN already exists.");
        }
        Book book = BookFactory.createBook(title, author, isbn, publicationYear);
        books.add(book);
        logger.info("Book added: " + book);
        return book;
    }

    /**
     * Removes a book from the inventory by ISBN.
     *
     * @param isbn the ISBN of the book to remove
     * @throws EntityNotFoundException if book not found
     */
    public void removeBook(String isbn) throws EntityNotFoundException {
        Book book = findBookByIsbn(isbn);
        if (!book.isAvailable()) {
            throw new InvalidInputException("Cannot remove a borrowed book.");
        }
        books.remove(book);
        logger.info("Book removed: " + book);
    }

    /**
     * Updates an existing book's details.
     *
     * @param isbn the ISBN of the book to update
     * @param title new title
     * @param author new author
     * @param publicationYear new publication year
     * @return the updated book
     * @throws EntityNotFoundException if book not found
     * @throws InvalidInputException if input invalid
     */
    public Book updateBook(String isbn, String title, String author, int publicationYear) throws EntityNotFoundException, InvalidInputException {
        Book book = findBookByIsbn(isbn);
        if (!InputValidator.isValidText(title) || !InputValidator.isValidText(author) ||
            !InputValidator.isValidPublicationYear(publicationYear)) {
            throw new InvalidInputException("Invalid book details provided.");
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(publicationYear);
        logger.info("Book updated: " + book);
        return book;
    }

    /**
     * Searches for books using the current search strategy.
     *
     * @param query the search query
     * @return list of matching books
     */
    public List<Book> searchBooks(String query) {
        return searchStrategy.search(books, query);
    }

    /**
     * Finds a book by ISBN.
     *
     * @param isbn the ISBN
     * @return the book
     * @throws EntityNotFoundException if not found
     */
    public Book findBookByIsbn(String isbn) throws EntityNotFoundException {
        return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Book with ISBN " + isbn + " not found."));
    }

    /**
     * Gets all books.
     *
     * @return list of all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Gets available books.
     *
     * @return list of available books
     */
    public List<Book> getAvailableBooks() {
        return books.stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
}