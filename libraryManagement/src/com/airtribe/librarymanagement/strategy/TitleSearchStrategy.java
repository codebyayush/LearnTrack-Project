package com.airtribe.librarymanagement.strategy;

import com.airtribe.librarymanagement.entity.Book;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Strategy for searching books by title.
 */
public class TitleSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }
}