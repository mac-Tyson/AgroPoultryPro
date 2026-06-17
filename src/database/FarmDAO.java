package database;

import model.HatcheryBatch;
import model.ProductionFlock;
import model.FeedInventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Handles database operations for biological assets and supply inventories.
 */
public class FarmDAO {

    public FarmDAO() {
        initializeBusinessTables();
    }

    /**
     * Creates structural tables for flocks, hatchery batches, and feed inventory if missing.
     */
    private void initializeBusinessTables() {
        String flockTable = "CREATE TABLE IF NOT EXISTS production_flocks (" +
                "flock_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "breed TEXT NOT NULL," +
                "headcount INTEGER NOT NULL," +
                "baseline_count INTEGER NOT NULL," +
                "daily_feed_kg REAL NOT NULL," +
                "avg_weight_kg REAL NOT NULL" +
                ");";

        String hatcheryTable = "CREATE TABLE IF NOT EXISTS hatchery_batches (" +
                "batch_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "breed TEXT NOT NULL," +
                "headcount INTEGER NOT NULL," +
                "baseline_count INTEGER NOT NULL," +
                "target_humidity REAL NOT NULL," +
                "incubation_days INTEGER NOT NULL," +
                "candling_state TEXT NOT NULL" +
                ");";

        String feedTable = "CREATE TABLE IF NOT EXISTS feed_inventory (" +
                "item_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "feed_name TEXT UNIQUE NOT NULL," +
                "quantity_kg REAL NOT NULL," +
                "min_threshold_kg REAL NOT NULL," +
                "cost_per_kg REAL NOT NULL" +
                ");";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(flockTable);
            stmt.execute(hatcheryTable);
            stmt.execute(feedTable);
        } catch (SQLException e) {
            System.err.println("Farm schema initialization warning: " + e.getMessage());
        }
    }

    /**
     * Inserts a new production flock record into the database.
     */
    public boolean insertProductionFlock(ProductionFlock flock) {
        String sql = "INSERT INTO production_flocks (breed, headcount, baseline_count, daily_feed_kg, avg_weight_kg) VALUES (?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, flock.getBreed());
            pstmt.setInt(2, flock.getCurrentHeadcount());
            pstmt.setInt(3, flock.getBaselineCount());
            pstmt.setDouble(4, flock.getDailyFeedUsageKg());
            pstmt.setDouble(5, flock.getAverageBirdWeightKg());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to insert production flock: " + e.getMessage());
            return false;
        }
    }

    /**
     * Inserts a new hatchery batch incubation track record.
     */
    public boolean insertHatcheryBatch(HatcheryBatch batch) {
        String sql = "INSERT INTO hatchery_batches (breed, headcount, baseline_count, target_humidity, incubation_days, candling_state) VALUES (?, ?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, batch.getBreed());
            pstmt.setInt(2, batch.getCurrentHeadcount());
            pstmt.setInt(3, batch.getBaselineCount());
            pstmt.setDouble(4, batch.getTargetHumidity());
            pstmt.setInt(5, batch.getCurrentIncubationDays());
            pstmt.setString(6, batch.getLatestCandlingState());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to insert hatchery batch: " + e.getMessage());
            return false;
        }
    }

    /**
     * Inserts or replaces a feed stock commodity inventory row.
     */
    public boolean saveFeedItem(FeedInventory feed) {
        String sql = "INSERT OR REPLACE INTO feed_inventory (feed_name, quantity_kg, min_threshold_kg, cost_per_kg) VALUES (?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, feed.getFeedName());
            pstmt.setDouble(2, feed.getCurrentQuantityKg());
            pstmt.setDouble(3, feed.getMinimumThresholdKg());
            pstmt.setDouble(4, feed.getCostPerKg());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Failed to preserve inventory item: " + e.getMessage());
            return false;
        }
    }
}