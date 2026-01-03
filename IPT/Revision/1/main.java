import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class main extends JFrame {
    // Database connection parameters
    private static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    //private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL_BASE = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "triplea";
    private static final String DB_URL = DB_URL_BASE + DB_NAME;
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    // Swing components
    private JTextField tfOrderId;
    private JTextField tfCustomer;
    private JTextField tfPhone;
    private JTextArea taAddress;
    private JComboBox cbProduct;
    private JSpinner spQty;
    private JTextField tfUnitPrice;
    private JLabel lblTotal;
    private JRadioButton rbCash, rbCard, rbOnline;
    private JCheckBox chkDelivery;
    private JButton btnSubmit, btnClear;

    public main() {
        // GUI
        setTitle("Triple A Bundle House");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(820, 560);
        setLocationRelativeTo(null);

        // call GUI
        initUI();

        // call database
        try {
            initDB();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database initialization error:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // GUI initialization
    private void initUI() {
        // menu bar
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu menuFile = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New Order");
        JMenuItem miExit = new JMenuItem("Exit");
        menuFile.add(miNew);
        menuFile.addSeparator();
        menuFile.add(miExit);

        // Order menu
        JMenu menuOrder = new JMenu("Order");
        JMenuItem miSearch = new JMenuItem("Search Order");
        JMenuItem miView = new JMenuItem("View All Orders");
        menuOrder.add(miSearch);
        menuOrder.add(miView);

        // Help menu
        JMenu menuHelp = new JMenu("Help");
        JMenuItem miAbout = new JMenuItem("About");
        menuHelp.add(miAbout);

        // menu bar assembly
        menuBar.add(menuFile);
        menuBar.add(menuOrder);
        menuBar.add(menuHelp);
        setJMenuBar(menuBar);

        // main panel
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(new EmptyBorder(12, 12, 12, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, 6, 6, 6);

        // row 0 - Order ID
        c.gridx = 0; c.gridy = 0; c.gridwidth = 1;
        p.add(new JLabel("Order ID:"), c);
        c.gridx = 1; c.gridy = 0; c.gridwidth = 2;
        tfOrderId = new JTextField();
        p.add(tfOrderId, c);
        c.gridx = 3; c.gridy = 0; c.gridwidth = 1;
        p.add(new JLabel("Custermer Name:"), c);
        c.gridx = 4; c.gridy = 0; c.gridwidth = 2;
        tfCustomer = new JTextField();
        p.add(tfCustomer, c);

        // row 1 - Phone and Product
        c.gridx = 0; c.gridy = 1; c.gridwidth = 1;
        p.add(new JLabel("Phone Number:"), c);
        c.gridx = 1; c.gridy = 1; c.gridwidth = 2;
        tfPhone = new JTextField();
        p.add(tfPhone, c);
        c.gridx = 3; c.gridy = 1; c.gridwidth = 1;
        p.add(new JLabel("Product:"), c);
        c.gridx = 4; c.gridy = 1; c.gridwidth = 2;
        cbProduct = new JComboBox(new String[] {"Bundle A", "Bundle B", "Bundle C", "Custom Bundle"});
        p.add(cbProduct, c);

        // row 2 - Address
        c.gridx = 0; c.gridy = 2; c.gridwidth = 1;
        p.add(new JLabel("Address:"), c);
        c.gridx = 1; c.gridy = 2; c.gridwidth = 5;
        taAddress = new JTextArea(4, 30);
        taAddress.setLineWrap(true);
        taAddress.setWrapStyleWord(true);
        JScrollPane scAddr = new JScrollPane(taAddress);
        p.add(scAddr, c);

        // row 3 - Quantity, Unit Price, Total
        c.gridx = 0; c.gridy = 3; c.gridwidth = 1;
        p.add(new JLabel("Quantity:"), c);
        c.gridx = 1; c.gridy = 3; c.gridwidth = 1;
        spQty = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        p.add(spQty, c);
        c.gridx = 2; c.gridy = 3; c.gridwidth = 1;
        p.add(new JLabel("Unit Price (RM):"), c);
        c.gridx = 3; c.gridy = 3; c.gridwidth = 1;
        tfUnitPrice = new JTextField("10.00");
        p.add(tfUnitPrice, c);
        c.gridx = 4; c.gridy = 3; c.gridwidth = 2;
        lblTotal = new JLabel("Total: RM 10.00");
        p.add(lblTotal, c);

        // row 4 - Payment, Delivery
        c.gridx = 0; c.gridy = 4; c.gridwidth = 1;
        p.add(new JLabel("Payment:"), c);
        c.gridx = 1; c.gridy = 4; c.gridwidth = 1;
        rbCash = new JRadioButton("Cash", true);
        rbCard = new JRadioButton("Card");
        rbOnline = new JRadioButton("Online");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbCash);
        bg.add(rbCard);
        bg.add(rbOnline);
        JPanel pPayment = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pPayment.add(rbCash);
        pPayment.add(rbCard);
        pPayment.add(rbOnline);
        p.add(pPayment, c);
        c.gridx = 3; c.gridy = 4; c.gridwidth = 3;
        chkDelivery = new JCheckBox("Delivery Required");
        p.add(chkDelivery, c);

        // row 5 - Buttons
        c.gridx = 1; c.gridy = 5; c.gridwidth = 1;
        btnSubmit = new JButton("Place Order");
        btnClear = new JButton("Clear Form");
        JPanel pButton = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pButton.add(btnSubmit);
        pButton.add(btnClear);
        p.add(pButton, c);

        // call layout
        getContentPane().add(p, BorderLayout.CENTER);

        // actions
        // menu actions
        miNew.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        miExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        miSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openSearch();
            }
        });
        miView.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showAll();
            }
        });
        miAbout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(main.this, "Triple A Bundle House\nMade by AxoGM\nVersion: Revision 5\n Uses Java Swing + MySQL", "About", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Event handlers
        spQty.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent e) {
                updateTotal();
            }
        });
        tfUnitPrice.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                updateTotal();
            }
        });
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                subOrder();
            }
        });
    }

    // action methods
    private void clearForm() {
        tfOrderId.setText("");
        tfCustomer.setText("");
        tfPhone.setText("");
        taAddress.setText("");
        cbProduct.setSelectedIndex(0);
        spQty.setValue(1);
        tfUnitPrice.setText("10.00");
        rbCash.setSelected(true);
        chkDelivery.setSelected(false);
        updateTotal();
    }

    private void openSearch() {
        final JDialog dlg = new JDialog(this, "Search Order", true);
        dlg.setSize(700, 420);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new BorderLayout(8, 8));

        // panel open
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.add(new JLabel("Search by Order ID or Customer Name:"));
        final JTextField tfSearch = new JTextField(24);
        top.add(tfSearch);
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        top.add(btnSearch);
        top.add(btnClear);
        dlg.add(top, BorderLayout.NORTH);

        // table result
        final DefaultTableModel model = new DefaultTableModel();
        final JTable table = new JTable(model);
        model.addColumn("Order ID");
        model.addColumn("Customer");
        model.addColumn("Phone");
        model.addColumn("Product");
        model.addColumn("Quantity");
        model.addColumn("Unit Price");
        model.addColumn("Total");
        model.addColumn("Payment");
        model.addColumn("Delivery");
        model.addColumn("Created At");
        JScrollPane sp = new JScrollPane(table);
        dlg.add(sp, BorderLayout.CENTER);

        // search action
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String q = tfSearch.getText().trim();
                model.setRowCount(0);
                if (q.length() == 0) {
                    JOptionPane.showMessageDialog(dlg, "Please enter search keyword.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                searchPopulate(q, model);
            }
        });
        // clear action
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tfSearch.setText("");
                model.setRowCount(0);
            }
        });
        // show detail
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        String detail = "";
                        for (int i = 0; i < table.getColumnCount(); i++) {
                            detail += table.getColumnName(i) + ": " + table.getValueAt(row, i) + "\n";
                        }
                        JOptionPane.showMessageDialog(dlg, detail, "Order Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        // display dialog
        dlg.setVisible(true);
    }

    // database search
    private void searchPopulate(String q, DefaultTableModel model) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            boolean isNumeric = false;
            int id = -1;
            try {
                id = Integer.parseInt(q);
                isNumeric = true;
            } catch (Exception e) {
                isNumeric = false;
            }
            if (isNumeric) {
                ps = conn.prepareStatement("SELECT order_id, customer, phone, product, quantity, unit_price, total, payment, delivery, created_at FROM orders WHERE order_id = ?");
                ps.setInt(1, id);
            } else {
                ps = conn.prepareStatement("SELECT order_id, customer, phone, product, quantity, unit_price, total, payment, delivery, created_at FROM orders WHERE customer LIKE ?");
                ps.setString(1, "%" + q + "%");
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                Vector row = new Vector();
                row.add(rs.getInt("order_id"));
                row.add(rs.getString("customer"));
                row.add(rs.getString("phone"));
                row.add(rs.getString("product"));
                row.add(rs.getInt("quantity"));
                row.add(rs.getDouble("unit_price"));
                row.add(rs.getDouble("total"));
                row.add(rs.getString("payment"));
                row.add(rs.getInt("delivery") == 1 ? "Yes" : "No");
                row.add(rs.getTimestamp("created_at"));
                model.addRow(row);
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No records found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error during search:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (rs != null) try {
                rs.close();
            } catch (Exception e) {}

            if (ps != null) try {
                ps.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }
    }

    private void showAll() {
        final JDialog dlg = new JDialog(this, "All Orders", true);
        dlg.setSize(820, 420);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new BorderLayout(8, 8));

        // table result
        final DefaultTableModel model = new DefaultTableModel();
        final JTable table = new JTable(model);
        String[] col = {
            "Order ID", "Customer", "Phone", "Product", "Quantity", "Unit Price", "Total", "Payment", "Delivery", "Created At"
        };
        for (int i = 0; i < col.length; i++) model.addColumn(col[i]);
        JScrollPane sp = new JScrollPane(table);
        dlg.add(sp, BorderLayout.CENTER);

        // populate data
        allOrder(model);

        // display dialog
        dlg.setVisible(true);
    }

    // database all order
    private void allOrder(DefaultTableModel model) {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            st = conn.createStatement();
            rs = st.executeQuery("SELECT order_id, customer, phone, product, quantity, unit_price, total, payment, delivery, created_at FROM orders ORDER BY created_at DESC");
            while (rs.next()) {
                Vector row = new Vector();
                row.add(rs.getInt("order_id"));
                row.add(rs.getString("customer"));
                row.add(rs.getString("phone"));
                row.add(rs.getString("product"));
                row.add(rs.getInt("quantity"));
                row.add(rs.getDouble("unit_price"));
                row.add(rs.getDouble("total"));
                row.add(rs.getString("payment"));
                row.add(rs.getInt("delivery") == 1 ? "Yes" : "No");
                row.add(rs.getTimestamp("created_at"));
                model.addRow(row);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving orders:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (rs != null) try {
                rs.close();
            } catch (Exception e) {}

            if (st != null) try {
                st.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }
    }

    private void updateTotal() {
        try {
            // get quantity, unit price
            int qty = ((Integer) spQty.getValue()).intValue();
            double unit = Double.parseDouble(tfUnitPrice.getText().trim());
            double total = qty * unit;
            lblTotal.setText(String.format("Total: RM %.2f", total));
        } catch (Exception ex) {
            lblTotal.setText("Total: RM 0.00");
        }
    }

    private void subOrder() {
        // validation
        String customer = tfCustomer.getText().trim();
        if (customer.length() == 0) {
            JOptionPane.showMessageDialog(this, "Please enter customer name.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String phone = tfPhone.getText().trim();
        String address = taAddress.getText().trim();
        String product = (String) cbProduct.getSelectedItem();
        int quantity = ((Integer) spQty.getValue()).intValue();
        double unit;
        try {
            unit = Double.parseDouble(tfUnitPrice.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid unit price.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        double total = quantity * unit;
        String payment = rbCash.isSelected() ? "Cash" : rbCard.isSelected() ? "Card" : "Online";
        boolean delivery = chkDelivery.isSelected();
        String orderId = tfOrderId.getText().trim();

        // confirmation
        String msg = "Please confirm order details:\n\n" + "Customer: " + customer + "\nPhone: " + phone + "\nProduct: " + product + "\nQuantity: " + quantity + String.format("\nUnit Price: RM %.2f\nTotal: RM %.2f\n", unit, total) + "Payment: " + payment + "\nDelivery: " + (delivery ? "Yes" : "No") + "\n\nProceed to place the order?";
        int res = JOptionPane.showConfirmDialog(this, msg, "Confirm Order", JOptionPane.YES_NO_OPTION);
        if (res != JOptionPane.YES_OPTION) return;

        // insert to database
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            if (orderId.length() > 0) {
                try {
                    int providedId = Integer.parseInt(orderId);
                    String sqlId = "INSERT INTO orders (order_id, customer, phone, address, product, quantity, unit_price, total, payment, delivery) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    ps = conn.prepareStatement(sqlId);
                    ps.setInt(1, providedId);
                    ps.setString(2, customer);
                    ps.setString(3, phone);
                    ps.setString(4, address);
                    ps.setString(5, product);
                    ps.setInt(6, quantity);
                    ps.setDouble(7, unit);
                    ps.setDouble(8, total);
                    ps.setString(9, payment);
                    ps.setInt(10, delivery ? 1 : 0);
                    ps.executeUpdate();
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(this, "Invalid Order ID. It must be a number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                String sql = "INSERT INTO orders (customer, phone, address, product, quantity, unit_price, total, payment, delivery) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                ps = conn.prepareStatement(sql);
                ps.setString(1, customer);
                ps.setString(2, phone);
                ps.setString(3, address);
                ps.setString(4, product);
                ps.setInt(5, quantity);
                ps.setDouble(6, unit);
                ps.setDouble(7, total);
                ps.setString(8, payment);
                ps.setInt(9, delivery ? 1 : 0);
                ps.executeUpdate();
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    int genId = keys.getInt(1);
                    tfOrderId.setText(String.valueOf(genId));
                }
            }
            JOptionPane.showMessageDialog(this, "Order placed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error placing order:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (ps != null) try {
                ps.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }
    }

    // Database initialization
    private void initDB() throws Exception {
        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new Exception("JDBC Driver not found.");
        }

        // connect to database
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DriverManager.getConnection(DB_URL_BASE, DB_USER, DB_PASS);
            stmt = conn.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
        } finally {
            if (stmt != null) try {
                stmt.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }

        // create table if not exists
        Connection c2 = null;
        PreparedStatement ps = null;
        try {
            c2 = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            String createSql = "CREATE TABLE IF NOT EXISTS orders (order_id INT NULL AUTO INCREMENT, customer VARCHAR(200) NOT NULL, phone VARCHAR(50), address TEXT, product VARCHAR(150), quantity INT, unit_price DOUBLE, payment VARCHAR(50), delivery TINYINT(1), created_at TIMESTAMP DEFAULT CURRENT TIMESTAMP, PRIMARY KEY(order_id))";
            ps = c2.prepareStatement(createSql);
            ps.executeUpdate();
        } finally {
            if (ps != null) try {
                ps.close();
            } catch (Exception e) {}

            if (c2 != null) try {
                c2.close();
            } catch (Exception e) {}
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                main frame = new main();
                frame.setVisible(true);
            }
        });
    }
}