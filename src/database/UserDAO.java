package database;

import model.Admin;
import model.Attendant;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object (DAO) managing data mapping lifecycle for User entities.
 */
public class UserDAO {

    /**
     * Validates user credentials against the database records.
     * @return A concrete Admin or Attendant object instance if valid; null otherwise.
     */
    public User authenticateUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("user_id");
                    String name = rs.getString("name");
                    String role = rs.getString("role");

                    if ("ADMIN".equalsIgnoreCase(role)) {
                        return new Admin(id, name, username, password);
                    } else {
                        return new Attendant(id, name, username, password);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Authentication transactional failure: " + e.getMessage());
        }
        return null;
    }

    /**
     * Persists a new user record into the database.
     * @return true if insertion succeeds, false otherwise.
     */
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (name, username, password, role) VALUES (?, ?, ?, ?);";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getRole());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Registration persistence failure: " + e.getMessage());
            return false;
        }
    }
}