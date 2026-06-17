package model;

/**
 * Demonstrates Inheritance & Method Overriding
 */
public class FeedAsset extends FarmAsset {
    private double quantity;
    private String unit;

    // Constructor invoking parent constructor
    public FeedAsset(int id, String name, double quantity, String unit) {
        super(id, name);
        this.quantity = quantity;
        this.unit = unit;
    }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    // Method Overriding (Polymorphism)
    @Override
    public String getAssetDetails() {
        return "Feed Asset: " + getName() + " | Stock: " + quantity + " " + unit;
    }
}