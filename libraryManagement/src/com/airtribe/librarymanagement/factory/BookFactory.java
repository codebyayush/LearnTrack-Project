package com.airtribe.librarymanagement.factory;

import com.airtribe.librarymanagement.entity.Book;
import com.airtribe.librarymanagement.exception.InvalidInputException;
import com.airtribe.librarymanagement.util.InputValidator;

/**
 * Factory class for creating Book instances.
 * Implements the Factory design pattern.
 */
public class BookFactory {

    /**
     * Creates a new Book instance with validation.
     *
     * @param title the title
     * @param author the author
     * @param isbn the ISBN
     * @param publicationYear the publication year
     * @return the created Book
     * @throws InvalidInputException if validation fails
     */
    public static Book createBook(String title, String author, String isbn, int publicationYear) throws InvalidInputException {
        if (!InputValidator.isValidText(title) || !InputValidator.isValidText(author) ||
            !InputValidator.isValidIsbn(isbn) || !InputValidator.isValidPublicationYear(publicationYear)) {
            throw new InvalidInputException("Invalid book details provided.");
        }
        return new Book(title, author, isbn, publicationYear);
    }
}