import javax.swing.*;
import java.awt.*;

/**
 * Main Menu GUI class
 * Provides navigation to all CRUD operations
 */
public class MainMenu extends JFrame {
    
    public MainMenu() {
        setTitle("Donation Management System - Main Menu");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(41, 128, 185);
                Color color2 = new Color(109, 213, 250);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Donation Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Manage Your Donations Efficiently");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        titlePanel.add(subtitleLabel);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Create styled buttons
        JButton btnAdd = createStyledButton("Add Donation", new Color(46, 204, 113));
        JButton btnView = createStyledButton("View Donations", new Color(52, 152, 219));
        JButton btnUpdate = createStyledButton("Update Donation", new Color(241, 196, 15));
        JButton btnDelete = createStyledButton("Delete Donation", new Color(231, 76, 60));
        JButton btnExit = createStyledButton("Exit", new Color(149, 165, 166));
        
        // Add action listeners
        btnAdd.addActionListener(e -> openAddDonation());
        btnView.addActionListener(e -> openViewDonations());
        btnUpdate.addActionListener(e -> openUpdateDonation());
        btnDelete.addActionListener(e -> openDeleteDonation());
        btnExit.addActionListener(e -> exitApplication());
        
        // Add buttons to panel
        buttonPanel.add(btnAdd, gbc);
        buttonPanel.add(btnView, gbc);
        buttonPanel.add(btnUpdate, gbc);
        buttonPanel.add(btnDelete, gbc);
        buttonPanel.add(btnExit, gbc);
        
        // Footer Panel
        JPanel footerPanel = new JPanel();
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        JLabel footerLabel = new JLabel("© 2025 Donation Management System");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.WHITE);
        footerPanel.add(footerLabel);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (getModel().isPressed()) {
                    g.setColor(bgColor.darker().darker());
                } else if (getModel().isRollover()) {
                    g.setColor(bgColor.darker());
                } else {
                    g.setColor(bgColor);
                }
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        button.setPreferredSize(new Dimension(300, 50));
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void openAddDonation() {
        AddDonationDialog dialog = new AddDonationDialog(this);
        dialog.setVisible(true);
    }
    
    private void openViewDonations() {
        ViewDonationsDialog dialog = new ViewDonationsDialog(this);
        dialog.setVisible(true);
    }
    
    private void openUpdateDonation() {
        UpdateDonationDialog dialog = new UpdateDonationDialog(this);
        dialog.setVisible(true);
    }
    
    private void openDeleteDonation() {
        DeleteDonationDialog dialog = new DeleteDonationDialog(this);
        dialog.setVisible(true);
    }
    
    private void exitApplication() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Exit Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(
                this,
                "Thank you for using Donation Management System!",
                "Goodbye",
                JOptionPane.INFORMATION_MESSAGE
            );
            System.exit(0);
        }
    }
}
