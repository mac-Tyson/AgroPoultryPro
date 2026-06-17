package database;

import model.FeedAsset;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedInventoryDAO {

    // CREATE
    public boolean addFeed(String name, double quantity, String unit) {
        String sql = "INSERT INTO feed_inventory (feed_name, quantity, unit) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setDouble(2, quantity);
            pstmt.setString(3, unit);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("CRUD Create Error: " + e.getMessage());
            return false;
        }
    }

    // READ & SEARCH feature combining filters
    public List<FeedAsset> getAllOrSearchFeed(String searchQuery) {
        List<FeedAsset> list = new ArrayList<>();
        String sql = "SELECT * FROM feed_inventory";
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            sql += " WHERE feed_name LIKE ?";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                pstmt.setString(1, "%" + searchQuery.trim() + "%");
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new FeedAsset(
                        rs.getInt("feed_id"),
                        rs.getString("feed_name"),
                        rs.getDouble("quantity"),
                        rs.getString("unit")
                ));
            }
        } catch (SQLException e) {
            System.err.println("CRUD Read/Search Error: " + e.getMessage());
        }
        return list;
    }

    // UPDATE
    public boolean updateFeed(int id, String name, double quantity, String unit) {
        String sql = "UPDATE feed_inventory SET feed_name = ?, quantity = ?, unit = ? WHERE feed_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setDouble(2, quantity);
            pstmt.setString(3, unit);
            pstmt.setInt(4, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("CRUD Update Error: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean deleteFeed(int id) {
        String sql = "DELETE FROM feed_inventory WHERE feed_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("CRUD Delete Error: " + e.getMessage());
            return false;
        }
    }
}