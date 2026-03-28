package com.airtribe.learntrack.entity;

/**
 * Base class representing a Person.
 * This class demonstrates encapsulation with private fields and public getters/setters.
 * It serves as a parent class for Student and potentially Trainer.
 */
public class Person {
    
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    
    /**
     * Default constructor.
     * Initializes all fields to default values.
     */
    public Person() {
        this.id = 0;
        this.firstName = "";
        this.lastName = "";
        this.email = "";
    }
    
    /**
     * Parameterized constructor with all fields.
     * 
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email address
     */
    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    
    /**
     * Gets the person's ID.
     * 
     * @return the ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Sets the person's ID.
     * 
     * @param id the ID to set
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Gets the person's first name.
     * 
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     * Sets the person's first name.
     * 
     * @param firstName the first name to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    /**
     * Gets the person's last name.
     * 
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     * Sets the person's last name.
     * 
     * @param lastName the last name to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    /**
     * Gets the person's email.
     * 
     * @return the email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Sets the person's email.
     * 
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Gets the full name of the person.
     * This method can be overridden in subclasses for specialized behavior.
     * 
     * @return the full name (firstName + lastName)
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Gets the display name of the person.
     * This method can be overridden in subclasses for specialized behavior.
     * 
     * @return the display name
     */
    public String getDisplayName() {
        return getFullName() + " (" + email + ")";
    }
    
    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
