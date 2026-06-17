package model;

/**
 * Demonstrates Inheritance by extending the base User template.
 */
public class Admin extends User {

    // Constructor 1: Matching the database-mapped parent constructor
    public Admin(int userId, String name, String username, String password) {
        super(userId, name, username, password, "ADMIN");
    }

    // Constructor 2: Overloaded for registering new admins locally
    public Admin(String name, String username, String password) {
        super(name, username, password, "ADMIN");
    }

    /**
     * Demonstrates Polymorphism (Method Overriding).
     * Explicitly allows administrative permissions for this role.
     */
    @Override
    public boolean hasAdministrativePrivileges() {
        return true;
    }
}