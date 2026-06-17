package model;

/**
 * Models micro-level incubation variables, extending BirdGroup.
 * Demonstrates Polymorphism via Method Overriding.
 */
public class HatcheryBatch extends BirdGroup {
    private double targetHumidity;
    private int currentIncubationDays;
    private String latestCandlingState;

    // Constructor 1: For database-mapped instances (with ID keys)
    public HatcheryBatch(int id, String breed, int currentHeadcount, int baselineCount,
                         double targetHumidity, int currentIncubationDays, String latestCandlingState) {
        super(id, breed, currentHeadcount, baselineCount);
        this.targetHumidity = targetHumidity;
        this.currentIncubationDays = currentIncubationDays;
        this.latestCandlingState = latestCandlingState;
    }

    // Constructor 2: Overloaded for initializing new incubation cycles locally
    public HatcheryBatch(String breed, int baselineCount, double targetHumidity) {
        super(breed, baselineCount);
        this.targetHumidity = targetHumidity;
        this.currentIncubationDays = 0;
        this.latestCandlingState = "PENDING";
    }

    // Strict Encapsulation: Checked accessors
    public double getTargetHumidity() { return targetHumidity; }
    public void setTargetHumidity(double humidity) { this.targetHumidity = humidity; }

    public int getCurrentIncubationDays() { return currentIncubationDays; }
    public void setCurrentIncubationDays(int days) {
        if (days >= 0) this.currentIncubationDays = days;
    }

    public String getLatestCandlingState() { return latestCandlingState; }
    public void setLatestCandlingState(String state) { this.latestCandlingState = state; }
}