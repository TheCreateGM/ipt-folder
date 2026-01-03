import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import com.toedter.calendar.JDateChooser;

/**
 * Update Donation Dialog
 * GUI for editing existing donation records
 */
public class UpdateDonationDialog extends JDialog {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtDonorName;
    private JComboBox<String> cbDonationType;
    private JTextField txtAmount;
    private JDateChooser dateChooser;
    private JTextField txtContactInfo;
    private JTextArea txtNotes;
    private JButton btnUpdate;
    private int selectedDonationId = -1;
    
    public UpdateDonationDialog(JFrame parent) {
        super(parent, "Update Donation", true);
        setSize(900, 700);
        setLocationRelativeTo(parent);
        
        initComponents();
        loadDonations();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel("Update Donation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Top Panel with table
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(Color.WHITE);
        
        JLabel selectLabel = new JLabel("Select a donation to update:");
        selectLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        String[] columnNames = {"ID", "Donor Name", "Type", "Amount", "Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.getTableHeader().setReorderingAllowed(false);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedDonation();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(850, 200));
        
        topPanel.add(selectLabel, BorderLayout.NORTH);
        topPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Edit Donation Details"));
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
        txtNotes = new JTextArea(3, 20);
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(txtNotes);
        formPanel.add(notesScroll, gbc);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnUpdate = createStyledButton("Update Donation", new Color(241, 196, 15));
        btnUpdate.setEnabled(false);
        btnUpdate.addActionListener(e -> updateDonation());
        
        JButton btnCancel = createStyledButton("Cancel", new Color(149, 165, 166));
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);
        
        // Add components
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(formPanel, BorderLayout.CENTER);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadDonations() {
        tableModel.setRowCount(0);
        List<Donation> donations = DatabaseManager.getAllDonations();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        for (Donation donation : donations) {
            Object[] row = {
                donation.getDonationId(),
                donation.getDonorName(),
                donation.getDonationType(),
                String.format("%.2f", donation.getAmount()),
                dateFormat.format(donation.getDonationDate())
            };
            tableModel.addRow(row);
        }
    }
    
    private void loadSelectedDonation() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            selectedDonationId = (int) tableModel.getValueAt(selectedRow, 0);
            
            // Get full donation details
            List<Donation> donations = DatabaseManager.getAllDonations();
            for (Donation donation : donations) {
                if (donation.getDonationId() == selectedDonationId) {
                    txtDonorName.setText(donation.getDonorName());
                    cbDonationType.setSelectedItem(donation.getDonationType());
                    txtAmount.setText(String.valueOf(donation.getAmount()));
                    dateChooser.setDate(donation.getDonationDate());
                    txtContactInfo.setText(donation.getContactInfo());
                    txtNotes.setText(donation.getNotes());
                    btnUpdate.setEnabled(true);
                    break;
                }
            }
        }
    }
    
    private void updateDonation() {
        if (selectedDonationId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a donation to update!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validation
        if (txtDonorName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter donor name!", 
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
        
        // Confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to update this donation?", 
            "Confirm Update", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            Donation donation = new Donation(
                selectedDonationId,
                txtDonorName.getText().trim(),
                cbDonationType.getSelectedItem().toString(),
                amount,
                dateChooser.getDate(),
                txtContactInfo.getText().trim(),
                txtNotes.getText().trim()
            );
            
            boolean success = DatabaseManager.updateDonation(donation);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Donation updated successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadDonations();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to update donation.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearForm() {
        txtDonorName.setText("");
        cbDonationType.setSelectedIndex(0);
        txtAmount.setText("");
        dateChooser.setDate(null);
        txtContactInfo.setText("");
        txtNotes.setText("");
        btnUpdate.setEnabled(false);
        selectedDonationId = -1;
        table.clearSelection();
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isEnabled()) {
                    g.setColor(new Color(189, 189, 189));
                } else if (getModel().isPressed()) {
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
