package model;

/**
 * Demonstrates Abstraction & Encapsulation
 */
public abstract class FarmAsset {
    // Encapsulation: private variables
    private int id;
    private String name;

    // Constructor
    public FarmAsset(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Polymorphism / Method Overloading Example
    public void logActivity() {
        System.out.println("Logging asset action for: " + name);
    }

    public void logActivity(String customNotes) {
        System.out.println("Asset " + name + " note: " + customNotes);
    }

    // Abstract method to be overridden by child classes
    public abstract String getAssetDetails();
}