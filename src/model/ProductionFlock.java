package model;

/**
 * Tracks agricultural metrics concerning daily feed usage and production outputs.
 * Demonstrates Inheritance by extending BirdGroup.
 */
public class ProductionFlock extends BirdGroup {
    private double dailyFeedUsageKg;
    private double averageBirdWeightKg;

    // Constructor 1: For database-mapped instances (with ID keys)
    public ProductionFlock(int id, String breed, int currentHeadcount, int baselineCount,
                           double dailyFeedUsageKg, double averageBirdWeightKg) {
        super(id, breed, currentHeadcount, baselineCount);
        this.dailyFeedUsageKg = dailyFeedUsageKg;
        this.averageBirdWeightKg = averageBirdWeightKg;
    }

    // Constructor 2: Overloaded for initializing fresh new production flocks locally
    public ProductionFlock(String breed, int baselineCount, double averageBirdWeightKg) {
        super(breed, baselineCount);
        this.dailyFeedUsageKg = 0.0;
        this.averageBirdWeightKg = averageBirdWeightKg;
    }

    // Strict Encapsulation: Guarded setters
    public double getDailyFeedUsageKg() { return dailyFeedUsageKg; }
    public void setDailyFeedUsageKg(double feedUsage) {
        if (feedUsage >= 0) this.dailyFeedUsageKg = feedUsage;
    }

    public double getAverageBirdWeightKg() { return averageBirdWeightKg; }
    public void setAverageBirdWeightKg(double weight) {
        if (weight >= 0) this.averageBirdWeightKg = weight;
    }
}