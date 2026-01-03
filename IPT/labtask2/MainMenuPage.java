import javax.swing.*;
import java.awt.*;

// Main Menu Page
public class MainMenuPage extends JFrame {
    
    public MainMenuPage() {
        setTitle("Ticketing Sales System - Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Title
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Main Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Menu
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        JButton salesButton = new JButton("Go to Ticketing Sales System");
        salesButton.setFont(new Font("Arial", Font.PLAIN, 14));
        salesButton.setBackground(new Color(70, 130, 180));
        salesButton.setForeground(Color.WHITE);
        salesButton.setFocusPainted(false);
        salesButton.setPreferredSize(new Dimension(250, 40));
        salesButton.addActionListener(e -> {
            dispose();
            new TicketingSalesPage();
        });
        
        gbc.gridy = 0;
        menuPanel.add(salesButton, gbc);
        
        JButton exitButton = new JButton("Exit Application");
        exitButton.setFont(new Font("Arial", Font.PLAIN, 14));
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setPreferredSize(new Dimension(250, 40));
        exitButton.addActionListener(e -> System.exit(0));
        
        gbc.gridy = 1;
        menuPanel.add(exitButton, gbc);
        
        add(menuPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenuPage());
    }
}
