import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * View Donations Dialog
 * Displays all donation records in a table format
 */
public class ViewDonationsDialog extends JDialog {
    private JTable table;
    private DefaultTableModel tableModel;
    
    public ViewDonationsDialog(JFrame parent) {
        super(parent, "View All Donations", true);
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
        JLabel titleLabel = new JLabel("All Donations");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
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
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnRefresh = createStyledButton("Refresh", new Color(52, 152, 219));
        btnRefresh.addActionListener(e -> loadDonations());
        
        JButton btnClose = createStyledButton("Close", new Color(149, 165, 166));
        btnClose.addActionListener(e -> dispose());
        
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnClose);
        
        // Info Panel
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(Color.WHITE);
        JLabel infoLabel = new JLabel("Total Donations: 0");
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(infoLabel);
        
        // Add components
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(Color.WHITE);
        southPanel.add(infoPanel, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(southPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadDonations() {
        // Clear existing rows
        tableModel.setRowCount(0);
        
        // Get donations from database
        List<Donation> donations = DatabaseManager.getAllDonations();
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        
        // Add rows to table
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
        
        // Update info label
        Component[] components = ((JPanel)((JPanel)getContentPane().getComponent(0))
            .getComponent(2)).getComponent(0).getParent().getComponents();
        for (Component comp : components) {
            if (comp instanceof JLabel) {
                ((JLabel)comp).setText("Total Donations: " + donations.size());
                break;
            }
        }
        
        if (donations.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No donations found in the database.", 
                "Information", 
                JOptionPane.INFORMATION_MESSAGE);
        }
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
