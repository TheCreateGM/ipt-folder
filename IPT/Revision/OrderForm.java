import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class OrderForm extends JFrame {
    // Swing Components (10+)
    private JTextField txtOrderId;
    private JTextField txtCustomerName;
    private JTextField txtPhoneNumber;
    private JTextField txtEmail;
    private JComboBox cmbProductType;
    private JSpinner spinQuantity;
    private JTextArea txtAddress;
    private JRadioButton rbDelivery;
    private JRadioButton rbPickup;
    private JCheckBox chkGiftWrap;
    private JButton btnSubmit;
    private JButton btnClear;
    private JButton btnCancel;
    
    private DatabaseConnection dbConnection;
    
    public OrderForm(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
        
        setTitle("New Order Form");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initComponents();
        
        setVisible(true);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        JLabel lblTitle = new JLabel("Triple A Bundle House - Order Form");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(lblTitle);
        
        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Order ID
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Order ID:"), gbc);
        gbc.gridx = 1;
        txtOrderId = new JTextField(20);
        txtOrderId.setText("ORD" + System.currentTimeMillis());
        txtOrderId.setEditable(false);
        formPanel.add(txtOrderId, gbc);
        
        // Customer Name
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Customer Name:*"), gbc);
        gbc.gridx = 1;
        txtCustomerName = new JTextField(20);
        formPanel.add(txtCustomerName, gbc);
        
        // Phone Number
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Phone Number:*"), gbc);
        gbc.gridx = 1;
        txtPhoneNumber = new JTextField(20);
        formPanel.add(txtPhoneNumber, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        formPanel.add(txtEmail, gbc);
        
        // Product Type
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Product Type:*"), gbc);
        gbc.gridx = 1;
        String[] products = {"Select Product", "Bundle A - RM50", "Bundle B - RM75", 
                            "Bundle C - RM100", "Bundle D - RM150", "Custom Bundle"};
        cmbProductType = new JComboBox(products);
        formPanel.add(cmbProductType, gbc);
        
        // Quantity
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Quantity:*"), gbc);
        gbc.gridx = 1;
        SpinnerModel spinnerModel = new SpinnerNumberModel(1, 1, 100, 1);
        spinQuantity = new JSpinner(spinnerModel);
        formPanel.add(spinQuantity, gbc);
        
        // Delivery Method
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Delivery Method:*"), gbc);
        gbc.gridx = 1;
        JPanel deliveryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbDelivery = new JRadioButton("Delivery");
        rbPickup = new JRadioButton("Pickup");
        rbDelivery.setSelected(true);
        ButtonGroup deliveryGroup = new ButtonGroup();
        deliveryGroup.add(rbDelivery);
        deliveryGroup.add(rbPickup);
        deliveryPanel.add(rbDelivery);
        deliveryPanel.add(rbPickup);
        formPanel.add(deliveryPanel, gbc);
        
        // Gift Wrap
        gbc.gridx = 0; gbc.gridy = 7;
        formPanel.add(new JLabel("Additional:"), gbc);
        gbc.gridx = 1;
        chkGiftWrap = new JCheckBox("Gift Wrap (+RM5)");
        formPanel.add(chkGiftWrap, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Address:*"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        txtAddress = new JTextArea(4, 20);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txtAddress);
        formPanel.add(scrollPane, gbc);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnSubmit = new JButton("Submit Order");
        btnClear = new JButton("Clear");
        btnCancel = new JButton("Cancel");
        
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                submitOrder();
            }
        });
        
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        
        btnCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                    OrderForm.this,
                    "Are you sure you want to cancel?",
                    "Cancel Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
        
        buttonPanel.add(btnSubmit);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnCancel);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void submitOrder() {
        // Validation
        if (txtCustomerName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter customer name!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (txtPhoneNumber.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter phone number!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (cmbProductType.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select a product!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (txtAddress.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter address!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Confirmation Dialog
        String orderSummary = "Order ID: " + txtOrderId.getText() + "\n" +
                            "Customer: " + txtCustomerName.getText() + "\n" +
                            "Phone: " + txtPhoneNumber.getText() + "\n" +
                            "Product: " + cmbProductType.getSelectedItem() + "\n" +
                            "Quantity: " + spinQuantity.getValue() + "\n" +
                            "Delivery: " + (rbDelivery.isSelected() ? "Delivery" : "Pickup") + "\n" +
                            "Gift Wrap: " + (chkGiftWrap.isSelected() ? "Yes" : "No");
        
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Please confirm your order:\n\n" + orderSummary,
            "Order Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            insertOrder();
        }
    }
    
    private void insertOrder() {
        String sql = "INSERT INTO orders (order_id, customer_name, phone_number, email, " +
                    "product_type, quantity, delivery_method, gift_wrap, address, order_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        
        try {
            PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql);
            pstmt.setString(1, txtOrderId.getText());
            pstmt.setString(2, txtCustomerName.getText());
            pstmt.setString(3, txtPhoneNumber.getText());
            pstmt.setString(4, txtEmail.getText());
            pstmt.setString(5, (String) cmbProductType.getSelectedItem());
            pstmt.setInt(6, (Integer) spinQuantity.getValue());
            pstmt.setString(7, rbDelivery.isSelected() ? "Delivery" : "Pickup");
            pstmt.setBoolean(8, chkGiftWrap.isSelected());
            pstmt.setString(9, txtAddress.getText());
            
            int result = pstmt.executeUpdate();
            
            if (result > 0) {
                JOptionPane.showMessageDialog(this, 
                    "Order submitted successfully!\nOrder ID: " + txtOrderId.getText(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                txtOrderId.setText("ORD" + System.currentTimeMillis());
            }
            
            pstmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error submitting order: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void clearForm() {
        txtCustomerName.setText("");
        txtPhoneNumber.setText("");
        txtEmail.setText("");
        cmbProductType.setSelectedIndex(0);
        spinQuantity.setValue(1);
        rbDelivery.setSelected(true);
        chkGiftWrap.setSelected(false);
        txtAddress.setText("");
    }
}
