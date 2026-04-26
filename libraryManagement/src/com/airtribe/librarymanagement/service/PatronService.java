package com.airtribe.librarymanagement.service;

import com.airtribe.librarymanagement.entity.Patron;
import com.airtribe.librarymanagement.exception.EntityNotFoundException;
import com.airtribe.librarymanagement.exception.InvalidInputException;
import com.airtribe.librarymanagement.util.IdGenerator;
import com.airtribe.librarymanagement.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Service class for managing patron operations.
 * Handles adding, updating, and retrieving patrons.
 */
public class PatronService {
    private static final Logger logger = Logger.getLogger(PatronService.class.getName());
    private List<Patron> patrons;

    public PatronService() {
        this.patrons = new ArrayList<>();
    }

    /**
     * Adds a new patron.
     *
     * @param name the name of the patron
     * @param email the email of the patron
     * @return the added patron
     * @throws InvalidInputException if input invalid
     */
    public Patron addPatron(String name, String email) throws InvalidInputException {
        if (!InputValidator.isValidText(name) || !InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid patron details provided.");
        }
        String id = "P" + IdGenerator.getNextPatronId();
        Patron patron = new Patron(id, name, email);
        patrons.add(patron);
        logger.info("Patron added: " + patron);
        return patron;
    }

    /**
     * Updates an existing patron's information.
     *
     * @param id the ID of the patron
     * @param name new name
     * @param email new email
     * @return the updated patron
     * @throws EntityNotFoundException if patron not found
     * @throws InvalidInputException if input invalid
     */
    public Patron updatePatron(String id, String name, String email) throws EntityNotFoundException, InvalidInputException {
        Patron patron = findPatronById(id);
        if (!InputValidator.isValidText(name) || !InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid patron details provided.");
        }
        patron.setName(name);
        patron.setEmail(email);
        logger.info("Patron updated: " + patron);
        return patron;
    }

    /**
     * Finds a patron by ID.
     *
     * @param id the patron ID
     * @return the patron
     * @throws EntityNotFoundException if not found
     */
    public Patron findPatronById(String id) throws EntityNotFoundException {
        return patrons.stream()
                .filter(patron -> patron.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Patron with ID " + id + " not found."));
    }

    /**
     * Gets all patrons.
     *
     * @return list of all patrons
     */
    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patrons);
    }
}