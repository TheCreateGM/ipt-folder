import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TripleABundleHouse extends JFrame {
    private DatabaseConnection dbConnection;
    
    public TripleABundleHouse() {
        setTitle("Triple A Bundle House - Order Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        dbConnection = new DatabaseConnection();
        
        createMenuBar();
        createWelcomePanel();
        
        setVisible(true);
    }
    
    private void createWelcomePanel() {
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        JLabel titleLabel = new JLabel("Triple A Bundle House");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Order Management System");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel statusLabel = new JLabel();
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        if (dbConnection.isConnected()) {
            statusLabel.setText("Database: Connected");
            statusLabel.setForeground(new Color(0, 128, 0));
        } else {
            statusLabel.setText("Database: Not Connected (Running in Demo Mode)");
            statusLabel.setForeground(new Color(255, 0, 0));
        }
        
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(titleLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(subtitleLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        centerPanel.add(statusLabel);
        centerPanel.add(Box.createVerticalGlue());
        
        welcomePanel.add(centerPanel, BorderLayout.CENTER);
        add(welcomePanel);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem newOrderItem = new JMenuItem("New Order");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        newOrderItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openOrderForm();
            }
        });
        
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                    TripleABundleHouse.this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        fileMenu.add(newOrderItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Order Menu
        JMenu orderMenu = new JMenu("Order");
        JMenuItem createOrderItem = new JMenuItem("Create Order");
        JMenuItem searchOrderItem = new JMenuItem("Search Order");
        
        createOrderItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openOrderForm();
            }
        });
        
        searchOrderItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openSearchPage();
            }
        });
        
        orderMenu.add(createOrderItem);
        orderMenu.add(searchOrderItem);
        
        // View Menu
        JMenu viewMenu = new JMenu("View");
        JMenuItem allOrdersItem = new JMenuItem("All Orders");
        JMenuItem refreshItem = new JMenuItem("Refresh");
        
        allOrdersItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openSearchPage();
            }
        });
        
        refreshItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    TripleABundleHouse.this,
                    "Page refreshed successfully!",
                    "Refresh",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        
        viewMenu.add(allOrdersItem);
        viewMenu.add(refreshItem);
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        
        aboutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    TripleABundleHouse.this,
                    "Triple A Bundle House\nOrder Management System\nVersion 1.0",
                    "About",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(orderMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void openOrderForm() {
        if (!dbConnection.isConnected()) {
            JOptionPane.showMessageDialog(this,
                "Database is not connected!\nPlease check the connection and restart the application.",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        new OrderForm(dbConnection);
    }
    
    private void openSearchPage() {
        if (!dbConnection.isConnected()) {
            JOptionPane.showMessageDialog(this,
                "Database is not connected!\nPlease check the connection and restart the application.",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        new SearchPage(dbConnection);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TripleABundleHouse();
            }
        });
    }
}
