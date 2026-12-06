package io.github.AOP2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:lab8.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite driver not found", e);
        }
    }

    public static void initialize() {
        String sql = """
            CREATE TABLE IF NOT EXISTS logs (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                method_name TEXT NOT NULL,
                event_type TEXT NOT NULL,
                timestamp TEXT NOT NULL,
                details TEXT
            )
            """;

        try (Connection connection = DriverManager.getConnection(URL);
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }

    public static void log(String methodName, String eventType, String details) {
        String sql = """
            INSERT INTO logs (method_name, event_type, timestamp, details)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection connection = DriverManager.getConnection(URL);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, methodName);
            statement.setString(2, eventType);
            statement.setString(3, LocalDateTime.now().toString());
            statement.setString(4, details);

            statement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Logging error: " + e.getMessage());
        }
    }
}