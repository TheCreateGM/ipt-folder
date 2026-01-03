import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * DonationManagementSystem - Main application class
 * Provides a menu-based GUI to access Insert and Search functionalities
 * 
 * Course: DFP50273 - Integrative Programming and Technology
 * Topic: Chapter 4 - Java Database Connectivity (JDBC)
 * Assessment: Practical Exercise 2
 */
public class DonationManagementSystem extends JFrame {
    
    /**
     * Constructor to initialize the main application window
     */
    public DonationManagementSystem() {
        setTitle("Donation Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    /**
     * Initialize GUI components
     */
    private void initComponents() {
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(33, 150, 243);
                Color color2 = new Color(21, 101, 192);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        
        JLabel lblTitle = new JLabel("Donation Management System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitle = new JLabel("Java Database Connectivity (JDBC)");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        lblSubtitle.setForeground(new Color(200, 230, 255));
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblCourse = new JLabel("DFP50273 - Chapter 4 - Practical Exercise 2");
        lblCourse.setFont(new Font("Arial", Font.ITALIC, 12));
        lblCourse.setForeground(new Color(180, 220, 255));
        lblCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(lblTitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(lblSubtitle);
        titlePanel.add(Box.createVerticalStrut(10));
        titlePanel.add(lblCourse);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // Center panel with buttons
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Create styled buttons
        JButton btnInsert = new JButton("Insert Donation");
        btnInsert.setPreferredSize(new Dimension(300, 50));
        btnInsert.setFont(new Font("Arial", Font.BOLD, 16));
        btnInsert.setBackground(new Color(76, 175, 80));
        btnInsert.setForeground(Color.BLACK);
        btnInsert.setToolTipText("Add new donation records");
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openInsertForm();
            }
        });
        
        JButton btnSearch = new JButton("Search Donation");
        btnSearch.setPreferredSize(new Dimension(300, 50));
        btnSearch.setFont(new Font("Arial", Font.BOLD, 16));
        btnSearch.setBackground(new Color(33, 150, 243));
        btnSearch.setForeground(Color.BLACK);
        btnSearch.setToolTipText("Search and view donations");
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openSearchForm();
            }
        });
        
        JButton btnTestConnection = new JButton("Test Connection");
        btnTestConnection.setPreferredSize(new Dimension(300, 50));
        btnTestConnection.setFont(new Font("Arial", Font.BOLD, 16));
        btnTestConnection.setBackground(new Color(255, 200, 0));
        btnTestConnection.setForeground(Color.BLACK);
        btnTestConnection.setToolTipText("Test database connectivity");
        btnTestConnection.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                testDatabaseConnection();
            }
        });
        
        JButton btnExit = new JButton("Exit");
        btnExit.setPreferredSize(new Dimension(300, 50));
        btnExit.setFont(new Font("Arial", Font.BOLD, 16));
        btnExit.setBackground(new Color(244, 67, 54));
        btnExit.setForeground(Color.BLACK);
        btnExit.setToolTipText("Close the application");
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                exitApplication();
            }
        });
        
        centerPanel.add(btnInsert, gbc);
        centerPanel.add(btnSearch, gbc);
        centerPanel.add(btnTestConnection, gbc);
        centerPanel.add(btnExit, gbc);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Footer panel
        JPanel footerPanel = new JPanel();
        footerPanel.setOpaque(false);
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        JLabel lblFooter = new JLabel("© 2025 - PSMZA ICT Department");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 10));
        lblFooter.setForeground(new Color(200, 230, 255));
        footerPanel.add(lblFooter);
        
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    
    /**
     * Opens the Insert Donation form
     */
    private void openInsertForm() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                DonationInsert insertForm = new DonationInsert();
                insertForm.setVisible(true);
            }
        });
    }
    
    /**
     * Opens the Search Donation form
     */
    private void openSearchForm() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                DonationSearch searchForm = new DonationSearch();
                searchForm.setVisible(true);
            }
        });
    }
    
    /**
     * Tests the database connection
     */
    private void testDatabaseConnection() {
        // Show loading message
        JDialog loadingDialog = new JDialog(this, "Testing Connection", true);
        loadingDialog.setLayout(new BorderLayout());
        loadingDialog.setSize(300, 100);
        loadingDialog.setLocationRelativeTo(this);
        
        JLabel loadingLabel = new JLabel("Testing database connection...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        loadingDialog.add(loadingLabel, BorderLayout.CENTER);
        
        // Test connection in background thread
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() {
                java.sql.Connection conn = DatabaseConnection.getConnection();
                if (conn != null) {
                    DatabaseConnection.closeConnection(conn);
                    return true;
                }
                return false;
            }
            
            @Override
            protected void done() {
                loadingDialog.dispose();
                try {
                    boolean success = get();
                    if (success) {
                        JOptionPane.showMessageDialog(
                            DonationManagementSystem.this,
                            "Database connection successful!\n\n" +
                            "✓ XAMPP MySQL is running\n" +
                            "✓ Database 'donation_db' is accessible\n" +
                            "✓ JDBC driver loaded successfully",
                            "Connection Test - Success",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            DonationManagementSystem.this,
                            "Database connection failed!\n\n" +
                            "Please ensure:\n" +
                            "1. XAMPP MySQL is running\n" +
                            "2. Database 'donation_db' exists\n" +
                            "3. MySQL Connector JAR is in classpath\n" +
                            "4. Username and password are correct",
                            "Connection Test - Failed",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        DonationManagementSystem.this,
                        "Error testing connection: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        };
        
        worker.execute();
        loadingDialog.setVisible(true);
    }
    
    /**
     * Exits the application with confirmation
     */
    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            System.out.println("Donation Management System closed.");
            System.exit(0);
        }
    }
    
    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and display the main window
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                DonationManagementSystem mainApp = new DonationManagementSystem();
                mainApp.setVisible(true);
                
                // Show welcome message
                JOptionPane.showMessageDialog(
                    mainApp,
                    "Welcome to Donation Management System!\n\n" +
                    "This system allows you to:\n" +
                    "• Insert new donation records\n" +
                    "• Search and view donations\n" +
                    "• Manage donor information\n\n" +
                    "Make sure XAMPP MySQL is running before using the system.",
                    "Welcome",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
    }
}
