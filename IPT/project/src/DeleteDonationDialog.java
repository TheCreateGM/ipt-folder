import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Delete Donation Dialog
 * GUI for removing donation records
 */
public class DeleteDonationDialog extends JDialog {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnDelete;
    
    public DeleteDonationDialog(JFrame parent) {
        super(parent, "Delete Donation", true);
        setSize(900, 600);
        setLocationRelativeTo(parent);
        
        initComponents();
        loadDonations();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);
        
        // Title
        JLabel titleLabel = new JLabel("Delete Donation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // Info Panel
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(new Color(255, 243, 205));
        infoPanel.setBorder(BorderFactory.createLineBorder(new Color(255, 193, 7), 2));
        JLabel warningLabel = new JLabel("⚠ Warning: Select a donation and click Delete to remove it permanently!");
        warningLabel.setFont(new Font("Arial", Font.BOLD, 12));
        warningLabel.setForeground(new Color(183, 28, 28));
        infoPanel.add(warningLabel);
        
        // Table
        String[] columnNames = {"ID", "Donor Name", "Type", "Amount", "Date", "Contact", "Notes"};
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
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(150);
        table.getColumnModel().getColumn(6).setPreferredWidth(200);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                btnDelete.setEnabled(table.getSelectedRow() >= 0);
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnDelete = createStyledButton("Delete Selected", new Color(231, 76, 60));
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(e -> deleteDonation());
        
        JButton btnRefresh = createStyledButton("Refresh", new Color(52, 152, 219));
        btnRefresh.addActionListener(e -> loadDonations());
        
        JButton btnClose = createStyledButton("Close", new Color(149, 165, 166));
        btnClose.addActionListener(e -> dispose());
        
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnClose);
        
        // Add components
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(infoPanel, BorderLayout.CENTER);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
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
                dateFormat.format(donation.getDonationDate()),
                donation.getContactInfo(),
                donation.getNotes()
            };
            tableModel.addRow(row);
        }
        
        btnDelete.setEnabled(false);
        
        if (donations.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No donations found in the database.", 
                "Information", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteDonation() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, 
                "Please select a donation to delete!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int donationId = (int) tableModel.getValueAt(selectedRow, 0);
        String donorName = (String) tableModel.getValueAt(selectedRow, 1);
        
        // Confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the donation from:\n" + donorName + "?\n\n" +
            "This action cannot be undone!", 
            "Confirm Deletion", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = DatabaseManager.deleteDonation(donationId);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Donation deleted successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadDonations();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to delete donation.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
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
