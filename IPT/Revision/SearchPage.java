import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SearchPage extends JFrame {
    private JTextField txtSearch;
    private JComboBox cmbSearchBy;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnClear;
    private JTable tableOrders;
    private DefaultTableModel tableModel;
    
    private DatabaseConnection dbConnection;
    
    public SearchPage(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
        
        setTitle("Search Orders");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initComponents();
        loadAllOrders();
        
        setVisible(true);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel lblTitle = new JLabel("Search Orders");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(lblTitle);
        
        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.add(new JLabel("Search by:"));
        
        String[] searchOptions = {"Order ID", "Customer Name", "Phone Number"};
        cmbSearchBy = new JComboBox(searchOptions);
        searchPanel.add(cmbSearchBy);
        
        txtSearch = new JTextField(20);
        searchPanel.add(txtSearch);
        
        btnSearch = new JButton("Search");
        btnShowAll = new JButton("Show All");
        btnClear = new JButton("Clear");
        
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchOrders();
            }
        });
        
        btnShowAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadAllOrders();
            }
        });
        
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtSearch.setText("");
                cmbSearchBy.setSelectedIndex(0);
            }
        });
        
        searchPanel.add(btnSearch);
        searchPanel.add(btnShowAll);
        searchPanel.add(btnClear);
        
        // Table Panel
        String[] columnNames = {"Order ID", "Customer Name", "Phone", "Product", 
                               "Quantity", "Delivery", "Gift Wrap", "Order Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableOrders = new JTable(tableModel);
        tableOrders.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableOrders.getTableHeader().setReorderingAllowed(false);
        
        tableOrders.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tableOrders.getSelectedRow();
                    if (row != -1) {
                        showOrderDetails(row);
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tableOrders);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnViewDetails = new JButton("View Details");
        JButton btnClose = new JButton("Close");
        
        btnViewDetails.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tableOrders.getSelectedRow();
                if (row != -1) {
                    showOrderDetails(row);
                } else {
                    JOptionPane.showMessageDialog(SearchPage.this,
                        "Please select an order to view details.",
                        "No Selection", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        btnClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        buttonPanel.add(btnViewDetails);
        buttonPanel.add(btnClose);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(searchPanel, BorderLayout.CENTER);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void loadAllOrders() {
        tableModel.setRowCount(0);
        
        if (dbConnection.getConnection() == null) {
            JOptionPane.showMessageDialog(this,
                "Database connection is not available!",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String sql = "SELECT order_id, customer_name, phone_number, product_type, " +
                    "quantity, delivery_method, gift_wrap, order_date FROM orders " +
                    "ORDER BY order_date DESC";
        
        try {
            Statement stmt = dbConnection.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getString("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("product_type"),
                    rs.getInt("quantity"),
                    rs.getString("delivery_method"),
                    rs.getBoolean("gift_wrap") ? "Yes" : "No",
                    rs.getTimestamp("order_date")
                };
                tableModel.addRow(row);
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error loading orders: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void searchOrders() {
        String searchText = txtSearch.getText().trim();
        
        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter search text!",
                "Search Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (dbConnection.getConnection() == null) {
            JOptionPane.showMessageDialog(this,
                "Database connection is not available!",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        tableModel.setRowCount(0);
        
        String searchBy = (String) cmbSearchBy.getSelectedItem();
        String columnName = "";
        
        if (searchBy.equals("Order ID")) {
            columnName = "order_id";
        } else if (searchBy.equals("Customer Name")) {
            columnName = "customer_name";
        } else if (searchBy.equals("Phone Number")) {
            columnName = "phone_number";
        }
        
        String sql = "SELECT order_id, customer_name, phone_number, product_type, " +
                    "quantity, delivery_method, gift_wrap, order_date FROM orders " +
                    "WHERE " + columnName + " LIKE ? ORDER BY order_date DESC";
        
        try {
            PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql);
            pstmt.setString(1, "%" + searchText + "%");
            ResultSet rs = pstmt.executeQuery();
            
            int count = 0;
            while (rs.next()) {
                Object[] row = {
                    rs.getString("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("product_type"),
                    rs.getInt("quantity"),
                    rs.getString("delivery_method"),
                    rs.getBoolean("gift_wrap") ? "Yes" : "No",
                    rs.getTimestamp("order_date")
                };
                tableModel.addRow(row);
                count++;
            }
            
            if (count == 0) {
                JOptionPane.showMessageDialog(this,
                    "No orders found matching your search.",
                    "Search Results", JOptionPane.INFORMATION_MESSAGE);
            }
            
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error searching orders: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void showOrderDetails(int row) {
        String orderId = (String) tableModel.getValueAt(row, 0);
        
        if (dbConnection.getConnection() == null) {
            JOptionPane.showMessageDialog(this,
                "Database connection is not available!",
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String sql = "SELECT * FROM orders WHERE order_id = ?";
        
        try {
            PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql);
            pstmt.setString(1, orderId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String details = "Order ID: " + rs.getString("order_id") + "\n" +
                               "Customer Name: " + rs.getString("customer_name") + "\n" +
                               "Phone Number: " + rs.getString("phone_number") + "\n" +
                               "Email: " + rs.getString("email") + "\n" +
                               "Product Type: " + rs.getString("product_type") + "\n" +
                               "Quantity: " + rs.getInt("quantity") + "\n" +
                               "Delivery Method: " + rs.getString("delivery_method") + "\n" +
                               "Gift Wrap: " + (rs.getBoolean("gift_wrap") ? "Yes" : "No") + "\n" +
                               "Address: " + rs.getString("address") + "\n" +
                               "Order Date: " + rs.getTimestamp("order_date");
                
                JOptionPane.showMessageDialog(this, details,
                    "Order Details", JOptionPane.INFORMATION_MESSAGE);
            }
            
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error loading order details: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
