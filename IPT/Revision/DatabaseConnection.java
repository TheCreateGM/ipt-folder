import java.sql.*;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/triple_a_bundle";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private Connection connection;
    private boolean isConnected = false;
    
    public DatabaseConnection() {
        try {
            // First try to connect without database to create it if needed
            Connection tempConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", USER, PASSWORD);
            Statement stmt = tempConn.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS triple_a_bundle");
            stmt.close();
            tempConn.close();
            
            // Now connect to the database
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            isConnected = true;
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.err.println("Connection failed!");
            System.err.println("Error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(null,
                "Database connection failed!\n" +
                "Error: " + e.getMessage() + "\n\n" +
                "Please ensure:\n" +
                "1. XAMPP MySQL is running (Start from XAMPP Control Panel)\n" +
                "2. MySQL is running on port 3306\n" +
                "3. Username is 'root' with no password\n\n" +
                "Then run database_setup.sql in phpMyAdmin",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    public boolean isConnected() {
        return isConnected;
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
