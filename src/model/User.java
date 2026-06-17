package model;

/**
 * Demonstrates Abstraction by acting as a base template for system users.
 */
public abstract class User {
    private int userId;
    private String name;
    private String username;
    private String password;
    private String role;

    // Constructor 1: For objects retrieved from the DB (with an established ID)
    public User(int userId, String name, String username, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Constructor 2: Overloaded for creating new users before they hit the DB
    public User(String name, String username, String password, String role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Polymorphic method to be overridden by subclasses to handle permissions
    public abstract boolean hasAdministrativePrivileges();

    // Strict Encapsulation: Public getters and setters with basic validation checks
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) {
        if(name != null && !name.trim().isEmpty()) this.name = name;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}