package model;

/**
 * Demonstrates Abstraction by encapsulating shared biological parameters
 * for specialized farm cohorts.
 */
public abstract class BirdGroup {
    private int id;
    private String breed;
    private int currentHeadcount;
    private int baselineCount;

    // Constructor 1: For database-mapped instances (with ID keys)
    public BirdGroup(int id, String breed, int currentHeadcount, int baselineCount) {
        this.id = id;
        this.breed = breed;
        this.currentHeadcount = currentHeadcount;
        this.baselineCount = baselineCount;
    }

    // Constructor 2: Overloaded for initializing new groups before data insertion
    public BirdGroup(String breed, int baselineCount) {
        this.breed = breed;
        this.baselineCount = baselineCount;
        this.currentHeadcount = baselineCount;
    }

    // Encapsulation: Checked accessors
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public int getCurrentHeadcount() { return currentHeadcount; }
    public void setCurrentHeadcount(int headcount) {
        if (headcount >= 0) this.currentHeadcount = headcount;
    }

    public int getBaselineCount() { return baselineCount; }
    public void setBaselineCount(int baseline) {
        if (baseline > 0) this.baselineCount = baseline;
    }
}