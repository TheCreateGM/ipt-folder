import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection class handles the connection to MySQL database
 * for the Donation Management System
 */
public class DatabaseConnection {
    
    // Database credentials for XAMPP MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/donation_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Default XAMPP MySQL password is empty
    
    /**
     * Establishes and returns a connection to the database
     * @return Connection object if successful, null otherwise
     */
    public static Connection getConnection() {
        Connection connection = null;
        
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            System.out.println("Database connection successful!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            System.err.println("Error: " + e.getMessage());
            System.err.println("\nPlease add mysql-connector-java.jar to your classpath.");
            
        } catch (SQLException e) {
            System.err.println("Failed to connect to database!");
            System.err.println("Error: " + e.getMessage());
            System.err.println("\nPlease ensure:");
            System.err.println("1. XAMPP MySQL is running");
            System.err.println("2. Database 'donation_db' exists");
            System.err.println("3. Username and password are correct");
        }
        
        return connection;
    }
    
    /**
     * Closes the database connection safely
     * @param connection The connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    
    /**
     * Tests the database connection
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Test the connection
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connection test successful!");
            closeConnection(conn);
        } else {
            System.out.println("Connection test failed!");
        }
    }
}
