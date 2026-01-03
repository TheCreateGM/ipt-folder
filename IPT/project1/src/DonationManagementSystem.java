import javax.swing.*;
import java.awt.*;

/**
 * Main class for Donation Management System
 * Entry point of the application
 */
public class DonationManagementSystem {
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Initialize database
        DatabaseManager.initializeDatabase();
        
        // Launch main menu
        SwingUtilities.invokeLater(() -> {
            MainMenu mainMenu = new MainMenu();
            mainMenu.setVisible(true);
        });
    }
}
