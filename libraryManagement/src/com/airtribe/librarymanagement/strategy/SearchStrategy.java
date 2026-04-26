package com.airtribe.librarymanagement.strategy;

import com.airtribe.librarymanagement.entity.Book;

import java.util.List;

/**
 * Strategy interface for searching books.
 * Implements the Strategy design pattern.
 */
public interface SearchStrategy {

    /**
     * Searches for books based on the query.
     *
     * @param books the list of books to search in
     * @param query the search query
     * @return list of matching books
     */
    List<Book> search(List<Book> books, String query);
}