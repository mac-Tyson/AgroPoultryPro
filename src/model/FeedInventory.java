package model;

/**
 * Demonstrates Encapsulation by shielding feed stock quantities and valuation metrics.
 */
public class FeedInventory {
    private int itemId;
    private String feedName;
    private double currentQuantityKg;
    private double minimumThresholdKg;
    private double costPerKg;

    // Constructor 1: For database-mapped inventory rows
    public FeedInventory(int itemId, String feedName, double currentQuantityKg, double minimumThresholdKg, double costPerKg) {
        this.itemId = itemId;
        this.feedName = feedName;
        this.currentQuantityKg = currentQuantityKg;
        this.minimumThresholdKg = minimumThresholdKg;
        this.costPerKg = costPerKg;
    }

    // Constructor 2: Overloaded for logging new supply types locally
    public FeedInventory(String feedName, double currentQuantityKg, double minimumThresholdKg, double costPerKg) {
        this.feedName = feedName;
        this.currentQuantityKg = currentQuantityKg;
        this.minimumThresholdKg = minimumThresholdKg;
        this.costPerKg = costPerKg;
    }

    // Encapsulation: Accessors enforcing boundary rules to stop negative values
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getFeedName() { return feedName; }
    public void setFeedName(String feedName) { this.feedName = feedName; }

    public double getCurrentQuantityKg() { return currentQuantityKg; }
    public void setCurrentQuantityKg(double quantity) {
        if (quantity >= 0) this.currentQuantityKg = quantity;
    }

    public double getMinimumThresholdKg() { return minimumThresholdKg; }
    public void setMinimumThresholdKg(double threshold) {
        if (threshold >= 0) this.minimumThresholdKg = threshold;
    }

    public double getCostPerKg() { return costPerKg; }
    public void setCostPerKg(double cost) {
        if (cost >= 0) this.costPerKg = cost;
    }
}