package com.airtribe.librarymanagement.observer;

/**
 * Observer interface for book availability notifications.
 * Implements the Observer design pattern.
 */
public interface BookAvailableObserver {

    /**
     * Called when a book becomes available.
     *
     * @param isbn the ISBN of the available book
     */
    void onBookAvailable(String isbn);
}