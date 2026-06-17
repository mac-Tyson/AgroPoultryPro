package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Handles connection lifecycles for your local SQLite database file.
 */
public class DatabaseConnection {
    private static final String CONNECTION_URL = "jdbc:sqlite:agropoultry.db";
    private static Connection connection = null;

    /**
     * Singleton access pattern returning a single persistent connection.
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Force-load the SQLite driver class to bypass auto-discovery environment issues
                Class.forName("org.sqlite.JDBC");

                // Connects or automatically creates the .db file if missing
                connection = DriverManager.getConnection(CONNECTION_URL);
                initializeDatabaseSchema();
            }
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Driver missing from classpath: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database connection initialization failure: " + e.getMessage());
        }
        return connection;
    }

    /**
     * Executes base scripts to build schema structural tables if missing.
     */
    private static void initializeDatabaseSchema() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "username TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "role TEXT NOT NULL" +
                ");";

        // ADDED FOR SUBMISSION CHECKLIST REQUIREMENTS: Full CRUD and Search support
        String createFeedTable = "CREATE TABLE IF NOT EXISTS feed_inventory (" +
                "feed_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "feed_name TEXT NOT NULL," +
                "quantity REAL NOT NULL," +
                "unit TEXT NOT NULL" +
                ");";

        try (Statement stmt = connection.createStatement()) {
            // Execute both table schema initialization queries
            stmt.execute(createUsersTable);
            stmt.execute(createFeedTable);

            // Seed a default administrator user if the system table is empty
            String seedAdmin = "INSERT OR IGNORE INTO users (user_id, name, username, password, role) " +
                    "VALUES (1, 'System Administrator', 'admin', 'admin123', 'ADMIN');";
            stmt.execute(seedAdmin);
        } catch (SQLException e) {
            System.err.println("Schema build warning: " + e.getMessage());
        }
    }
}