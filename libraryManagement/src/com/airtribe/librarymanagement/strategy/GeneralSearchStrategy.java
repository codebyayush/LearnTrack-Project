package com.airtribe.librarymanagement.strategy;

import com.airtribe.librarymanagement.entity.Book;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Strategy for general search across title, author, and ISBN.
 */
public class GeneralSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(lowerQuery) ||
                               book.getAuthor().toLowerCase().contains(lowerQuery) ||
                               book.getIsbn().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }
}