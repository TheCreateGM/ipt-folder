package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection class handles the connection to MySQL database
 * This class uses Singleton pattern to ensure only one connection instance
 */
public class DatabaseConnection {
    
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/notes_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Default XAMPP password is empty
    
    // Single connection instance
    private static Connection connection = null;
    
    /**
     * Private constructor to prevent instantiation
     */
    private DatabaseConnection() {
    }
    
    /**
     * Get database connection
     * Creates a new connection if one doesn't exist
     * @return Connection object or null if connection fails
     */
    public static Connection getConnection() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Create connection if it doesn't exist or is closed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connected successfully!");
            }
            
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            System.err.println("Please add mysql-connector-java JAR to your project.");
            e.printStackTrace();
            return null;
            
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            System.err.println("Please check:");
            System.err.println("1. XAMPP MySQL service is running");
            System.err.println("2. Database 'notes_db' exists");
            System.err.println("3. Connection credentials are correct");
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Close the database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection!");
            e.printStackTrace();
        }
    }
    
    /**
     * Test the database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        Connection conn = getConnection();
        return conn != null;
    }
}
