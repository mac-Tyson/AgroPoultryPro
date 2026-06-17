package model;

/**
 * Demonstrates Inheritance by extending the base User template.
 */
public class Attendant extends User {

    // Constructor 1: Matching the database-mapped parent constructor
    public Attendant(int userId, String name, String username, String password) {
        super(userId, name, username, password, "ATTENDANT");
    }

    // Constructor 2: Overloaded for registering new attendants locally
    public Attendant(String name, String username, String password) {
        super(name, username, password, "ATTENDANT");
    }

    /**
     * Demonstrates Polymorphism (Method Overriding).
     * Explicitly restricts administrative capabilities for standard attendants.
     */
    @Override
    public boolean hasAdministrativePrivileges() {
        return false;
    }
}