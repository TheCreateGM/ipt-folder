import javax.swing.*;

/**
 * Main Application Entry Point
 * Initializes the Donation Management System
 */
public class DonationManagementApp {
    
    public static void main(String[] args) {
        // Set Look and Feel to cross-platform (Metal) for consistent button rendering
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Launch the main menu on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainMenu mainMenu = new MainMenu();
            mainMenu.setVisible(true);
        });
    }
}
