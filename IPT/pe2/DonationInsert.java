import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * DonationInsert class provides GUI for inserting donation records
 * Uses PreparedStatement for secure database operations
 */
public class DonationInsert extends JFrame {
    
    // GUI Components
    private JTextField txtDonorName;
    private JTextField txtAmount;
    private JTextField txtDate;
    private JTextField txtContact;
    private JTextField txtEmail;
    private JButton btnInsert;
    private JButton btnClear;
    private JButton btnBack;
    private JTextArea txtAreaStatus;
    
    /**
     * Constructor to initialize the Insert Donation form
     */
    public DonationInsert() {
        setTitle("Insert Donation");
        setSize(500, 550);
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
        JLabel lblTitle = new JLabel("Insert New Donation", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Donation Details"));
        
        // Donor Name
        formPanel.add(new JLabel("Donor Name: *"));
        txtDonorName = new JTextField(20);
        formPanel.add(txtDonorName);
        
        // Donation Amount
        formPanel.add(new JLabel("Amount (RM): *"));
        txtAmount = new JTextField(20);
        formPanel.add(txtAmount);
        
        // Donation Date
        formPanel.add(new JLabel("Date (YYYY-MM-DD): *"));
        txtDate = new JTextField(20);
        txtDate.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        formPanel.add(txtDate);
        
        // Contact Number
        formPanel.add(new JLabel("Contact Number:"));
        txtContact = new JTextField(20);
        formPanel.add(txtContact);
        
        // Email
        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField(20);
        formPanel.add(txtEmail);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnInsert = new JButton("Insert Donation");
        btnInsert.setBackground(new Color(76, 175, 80));
        btnInsert.setForeground(Color.BLACK);
        btnInsert.setFont(new Font("Arial", Font.BOLD, 14));
        btnInsert.setFocusPainted(false);
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                insertDonation();
            }
        });
        
        btnClear = new JButton("Clear Form");
        btnClear.setBackground(new Color(255, 200, 0));
        btnClear.setForeground(Color.BLACK);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        
        btnBack = new JButton("Back");
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        buttonPanel.add(btnInsert);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnBack);
        
        // Status area
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createTitledBorder("Status"));
        
        txtAreaStatus = new JTextArea(5, 40);
        txtAreaStatus.setEditable(false);
        txtAreaStatus.setLineWrap(true);
        txtAreaStatus.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txtAreaStatus);
        statusPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(statusPanel, BorderLayout.CENTER);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Validates input fields
     * @return true if all required fields are valid, false otherwise
     */
    private boolean validateInput() {
        // Check donor name
        if (txtDonorName.getText().trim().isEmpty()) {
            showMessage("Error: Donor name is required!", "error");
            txtDonorName.requestFocus();
            return false;
        }
        
        // Check and validate amount
        if (txtAmount.getText().trim().isEmpty()) {
            showMessage("Error: Donation amount is required!", "error");
            txtAmount.requestFocus();
            return false;
        }
        
        try {
            double amount = Double.parseDouble(txtAmount.getText().trim());
            if (amount <= 0) {
                showMessage("Error: Donation amount must be greater than 0!", "error");
                txtAmount.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showMessage("Error: Invalid amount format! Please enter a valid number.", "error");
            txtAmount.requestFocus();
            return false;
        }
        
        // Check and validate date
        if (txtDate.getText().trim().isEmpty()) {
            showMessage("Error: Donation date is required!", "error");
            txtDate.requestFocus();
            return false;
        }
        
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            dateFormat.setLenient(false);
            dateFormat.parse(txtDate.getText().trim());
        } catch (ParseException e) {
            showMessage("Error: Invalid date format! Please use YYYY-MM-DD format.", "error");
            txtDate.requestFocus();
            return false;
        }
        
        // Validate email format if provided
        if (!txtEmail.getText().trim().isEmpty()) {
            String email = txtEmail.getText().trim();
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                showMessage("Warning: Invalid email format!", "warning");
            }
        }
        
        return true;
    }
    
    /**
     * Inserts donation record into database using PreparedStatement
     */
    private void insertDonation() {
        // Validate input
        if (!validateInput()) {
            return;
        }
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            // Get database connection
            conn = DatabaseConnection.getConnection();
            
            if (conn == null) {
                showMessage("Error: Unable to connect to database!\nPlease ensure XAMPP MySQL is running.", "error");
                return;
            }
            
            // Prepare SQL statement with PreparedStatement (prevents SQL injection)
            String sql = "INSERT INTO donations (donor_name, donation_amount, donation_date, contact_number, email) " +
                         "VALUES (?, ?, ?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);
            
            // Set parameters
            pstmt.setString(1, txtDonorName.getText().trim());
            pstmt.setDouble(2, Double.parseDouble(txtAmount.getText().trim()));
            pstmt.setString(3, txtDate.getText().trim());
            pstmt.setString(4, txtContact.getText().trim().isEmpty() ? null : txtContact.getText().trim());
            pstmt.setString(5, txtEmail.getText().trim().isEmpty() ? null : txtEmail.getText().trim());
            
            // Execute insert
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                showMessage("Success! Donation has been recorded successfully.\n" +
                           "Donor: " + txtDonorName.getText().trim() + "\n" +
                           "Amount: RM " + txtAmount.getText().trim(), "success");
                clearForm();
            } else {
                showMessage("Error: Failed to insert donation record.", "error");
            }
            
        } catch (SQLException e) {
            showMessage("Database Error: " + e.getMessage() + "\n" +
                       "Please check your database connection and table structure.", "error");
            e.printStackTrace();
            
        } catch (Exception e) {
            showMessage("Unexpected Error: " + e.getMessage(), "error");
            e.printStackTrace();
            
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                System.err.println("Error closing resources: " + e.getMessage());
            }
        }
    }
    
    /**
     * Clears all input fields
     */
    private void clearForm() {
        txtDonorName.setText("");
        txtAmount.setText("");
        txtDate.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        txtContact.setText("");
        txtEmail.setText("");
        txtAreaStatus.setText("");
        txtDonorName.requestFocus();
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
                new DonationInsert().setVisible(true);
            }
        });
    }
}
