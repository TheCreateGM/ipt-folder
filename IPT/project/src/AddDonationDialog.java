import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.toedter.calendar.JDateChooser;

/**
 * Add Donation Dialog
 * GUI for creating new donation records
 */
public class AddDonationDialog extends JDialog {
    private JTextField txtDonorName;
    private JComboBox<String> cbDonationType;
    private JTextField txtAmount;
    private JDateChooser dateChooser;
    private JTextField txtContactInfo;
    private JTextArea txtNotes;
    
    public AddDonationDialog(JFrame parent) {
        super(parent, "Add New Donation", true);
        setSize(500, 600);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel("Add New Donation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Donor Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Donor Name:"), gbc);
        gbc.gridx = 1;
        txtDonorName = new JTextField(20);
        formPanel.add(txtDonorName, gbc);
        
        // Donation Type
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Donation Type:"), gbc);
        gbc.gridx = 1;
        String[] types = {"Money", "Food", "Clothing", "Volunteer Hours", "Other"};
        cbDonationType = new JComboBox<>(types);
        formPanel.add(cbDonationType, gbc);
        
        // Amount
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1;
        txtAmount = new JTextField(20);
        formPanel.add(txtAmount, gbc);
        
        // Donation Date
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Donation Date:"), gbc);
        gbc.gridx = 1;
        dateChooser = new JDateChooser();
        dateChooser.setDate(new Date());
        dateChooser.setDateFormatString("yyyy-MM-dd");
        formPanel.add(dateChooser, gbc);
        
        // Contact Info
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Contact Info:"), gbc);
        gbc.gridx = 1;
        txtContactInfo = new JTextField(20);
        formPanel.add(txtContactInfo, gbc);
        
        // Notes
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        txtNotes = new JTextArea(5, 20);
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txtNotes);
        formPanel.add(scrollPane, gbc);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnSave = createStyledButton("Save Donation", new Color(46, 204, 113));
        btnSave.addActionListener(e -> saveDonation());
        
        JButton btnCancel = createStyledButton("Cancel", new Color(231, 76, 60));
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        // Add components to main panel
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void saveDonation() {
        // Validation
        if (txtDonorName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter donor name!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (txtAmount.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter amount!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        double amount;
        try {
            amount = Double.parseDouble(txtAmount.getText().trim());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be greater than 0!", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (dateChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Please select a date!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create donation object
        Donation donation = new Donation(
            txtDonorName.getText().trim(),
            cbDonationType.getSelectedItem().toString(),
            amount,
            dateChooser.getDate(),
            txtContactInfo.getText().trim(),
            txtNotes.getText().trim()
        );
        
        // Save to database
        boolean success = DatabaseManager.addDonation(donation);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Donation added successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to add donation. Please check database connection.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        txtDonorName.setText("");
        cbDonationType.setSelectedIndex(0);
        txtAmount.setText("");
        dateChooser.setDate(new Date());
        txtContactInfo.setText("");
        txtNotes.setText("");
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
        button.setForeground(Color.WHITE);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
}
