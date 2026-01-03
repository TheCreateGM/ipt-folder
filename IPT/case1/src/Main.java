import database.DatabaseConnection;
import gui.LoginFrame;

import javax.swing.*;

/**
 * Main class - Entry point for the Note Application
 * This class initializes the application and shows the login window
 */
public class Main {
    
    /**
     * Main method - Application starts here
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Print welcome message
        System.out.println("========================================");
        System.out.println("   Note Application Starting...");
        System.out.println("========================================");
        
        // Test database connection
        System.out.println("\nTesting database connection...");
        if (DatabaseConnection.testConnection()) {
            System.out.println("✓ Database connection successful!");
        } else {
            System.err.println("✗ Database connection failed!");
            System.err.println("\nPlease check:");
            System.err.println("1. XAMPP is installed and running");
            System.err.println("2. MySQL service is started in XAMPP");
            System.err.println("3. Database 'notes_db' exists");
            System.err.println("4. MySQL Connector/J JAR is in classpath");
            
            // Show error dialog
            JOptionPane.showMessageDialog(null,
                "Database connection failed!\n\n" +
                "Please ensure:\n" +
                "1. XAMPP MySQL service is running\n" +
                "2. Database 'notes_db' exists\n" +
                "3. Run the setup.sql script in phpMyAdmin",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
            
            System.exit(1);
        }
        
        // Set look and feel to system default for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            System.out.println("✓ UI Look and Feel set successfully!");
        } catch (Exception e) {
            System.err.println("✗ Failed to set Look and Feel");
            e.printStackTrace();
        }
        
        // Create and show the login window
        SwingUtilities.invokeLater(() -> {
            System.out.println("\nLaunching Login Window...");
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
            System.out.println("✓ Application ready!");
            System.out.println("========================================\n");
        });
    }
}
