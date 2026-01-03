import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * DonationSearch class provides GUI for searching donation records
 * Uses PreparedStatement and ResultSet for secure database operations
 */
public class DonationSearch extends JFrame {
    
    // GUI Components
    private JTextField txtSearchName;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnClear;
    private JButton btnBack;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JTextArea txtAreaStatus;
    private JLabel lblRecordCount;
    
    /**
     * Constructor to initialize the Search Donation form
     */
    public DonationSearch() {
        setTitle("Search Donation");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    /**
     * Initialize GUI components
     */
    private void initComponents() {
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Title label
        JLabel lblTitle = new JLabel("Search Donations", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Criteria"));
        
        searchPanel.add(new JLabel("Donor Name:"));
        txtSearchName = new JTextField(25);
        searchPanel.add(txtSearchName);
        
        btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(33, 150, 243));
        btnSearch.setForeground(Color.BLACK);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchDonation();
            }
        });
        searchPanel.add(btnSearch);
        
        btnShowAll = new JButton("Show All");
        btnShowAll.setBackground(new Color(76, 175, 80));
        btnShowAll.setForeground(Color.BLACK);
        btnShowAll.setFont(new Font("Arial", Font.BOLD, 14));
        btnShowAll.setFocusPainted(false);
        btnShowAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showAllDonations();
            }
        });
        searchPanel.add(btnShowAll);
        
        btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearResults();
            }
        });
        searchPanel.add(btnClear);
        
        btnBack = new JButton("Back");
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        searchPanel.add(btnBack);
        
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Search Results"));
        
        // Create table
        String[] columnNames = {"ID", "Donor Name", "Amount (RM)", "Date", "Contact", "Email", "Created At"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        resultTable = new JTable(tableModel);
        resultTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        resultTable.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        resultTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        resultTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        resultTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        resultTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        resultTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        resultTable.getColumnModel().getColumn(5).setPreferredWidth(150);
        resultTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(resultTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Record count label
        lblRecordCount = new JLabel("No records to display");
        lblRecordCount.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        tablePanel.add(lblRecordCount, BorderLayout.SOUTH);
        
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createTitledBorder("Status"));
        
        txtAreaStatus = new JTextArea(3, 40);
        txtAreaStatus.setEditable(false);
        txtAreaStatus.setLineWrap(true);
        txtAreaStatus.setWrapStyleWord(true);
        JScrollPane statusScrollPane = new JScrollPane(txtAreaStatus);
        statusPanel.add(statusScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Add Enter key listener to search field
        txtSearchName.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchDonation();
                }
            }
        });
    }
    
    /**
     * Searches for donations by donor name using PreparedStatement
     */
    private void searchDonation() {
        String donorName = txtSearchName.getText().trim();
        
        if (donorName.isEmpty()) {
            showMessage("Please enter a donor name to search.", "warning");
            txtSearchName.requestFocus();
            return;
        }
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            // Get database connection
            conn = DatabaseConnection.getConnection();
            
            if (conn == null) {
                showMessage("Error: Unable to connect to database!\nPlease ensure XAMPP MySQL is running.", "error");
                return;
            }
            
            // Prepare SQL statement with PreparedStatement (prevents SQL injection)
            String sql = "SELECT * FROM donations WHERE donor_name LIKE ? ORDER BY donation_date DESC";
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + donorName + "%"); // Use LIKE for partial matching
            
            // Execute query
            rs = pstmt.executeQuery();
            
            // Clear existing table data
            tableModel.setRowCount(0);
            
            int recordCount = 0;
            double totalAmount = 0.0;
            
            // Process ResultSet
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("donor_name"),
                    String.format("%.2f", rs.getDouble("donation_amount")),
                    rs.getString("donation_date"),
                    rs.getString("contact_number") != null ? rs.getString("contact_number") : "N/A",
                    rs.getString("email") != null ? rs.getString("email") : "N/A",
                    rs.getTimestamp("created_at")
                };
                tableModel.addRow(row);
                recordCount++;
                totalAmount += rs.getDouble("donation_amount");
            }
            
            if (recordCount > 0) {
                lblRecordCount.setText("Found " + recordCount + " record(s) | Total Amount: RM " + 
                                      String.format("%.2f", totalAmount));
                showMessage("Search completed successfully!\nFound " + recordCount + 
                           " donation(s) for donor: " + donorName, "success");
            } else {
                lblRecordCount.setText("No records found");
                showMessage("No donations found for donor: " + donorName + 
                           "\nPlease try a different name or check spelling.", "warning");
            }
            
        } catch (SQLException e) {
            showMessage("Database Error: " + e.getMessage() + "\n" +
                       "Please check your database connection.", "error");
            e.printStackTrace();
            
        } catch (Exception e) {
            showMessage("Unexpected Error: " + e.getMessage(), "error");
            e.printStackTrace();
            
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
    
    /**
     * Displays all donations in the database
     */
    private void showAllDonations() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            // Get database connection
            conn = DatabaseConnection.getConnection();
            
            if (conn == null) {
                showMessage("Error: Unable to connect to database!\nPlease ensure XAMPP MySQL is running.", "error");
                return;
            }
            
            // Create statement
            stmt = conn.createStatement();
            
            // Execute query
            String sql = "SELECT * FROM donations ORDER BY donation_date DESC";
            rs = stmt.executeQuery(sql);
            
            // Clear existing table data
            tableModel.setRowCount(0);
            
            int recordCount = 0;
            double totalAmount = 0.0;
            
            // Process ResultSet
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("donor_name"),
                    String.format("%.2f", rs.getDouble("donation_amount")),
                    rs.getString("donation_date"),
                    rs.getString("contact_number") != null ? rs.getString("contact_number") : "N/A",
                    rs.getString("email") != null ? rs.getString("email") : "N/A",
                    rs.getTimestamp("created_at")
                };
                tableModel.addRow(row);
                recordCount++;
                totalAmount += rs.getDouble("donation_amount");
            }
            
            if (recordCount > 0) {
                lblRecordCount.setText("Total: " + recordCount + " record(s) | Total Amount: RM " + 
                                      String.format("%.2f", totalAmount));
                showMessage("Successfully retrieved all donations from database.", "success");
            } else {
                lblRecordCount.setText("No records in database");
                showMessage("No donations found in database.\nPlease insert some donations first.", "warning");
            }
            
            // Clear search field
            txtSearchName.setText("");
            
        } catch (SQLException e) {
            showMessage("Database Error: " + e.getMessage() + "\n" +
                       "Please check your database connection.", "error");
            e.printStackTrace();
            
        } catch (Exception e) {
            showMessage("Unexpected Error: " + e.getMessage(), "error");
            e.printStackTrace();
            
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
    
    /**
     * Clears the search results and status
     */
    private void clearResults() {
        txtSearchName.setText("");
        tableModel.setRowCount(0);
        lblRecordCount.setText("No records to display");
        txtAreaStatus.setText("");
        txtSearchName.requestFocus();
    }
    
    /**
     * Displays message in status area
     * @param message The message to display
     * @param type The type of message (success, error, warning)
     */
    private void showMessage(String message, String type) {
        txtAreaStatus.setText(message);
        
        if (type.equals("success")) {
            txtAreaStatus.setForeground(new Color(46, 125, 50));
        } else if (type.equals("error")) {
            txtAreaStatus.setForeground(new Color(198, 40, 40));
        } else if (type.equals("warning")) {
            txtAreaStatus.setForeground(new Color(255, 152, 0));
        }
    }
    
    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new DonationSearch().setVisible(true);
            }
        });
    }
}
