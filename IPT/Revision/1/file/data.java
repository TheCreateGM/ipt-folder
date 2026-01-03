import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class data {
    public static final String JDBC = "com.mysql.jdbc:Driver";
    public static final String DBURL_B = "jdbc:mysql://localhost:3306/";
    public static final String DBNAME = "triplea";
    public static final String DBURL = DBURL_B + DBNAME;
    public static final String USER = "root";
    public static final String PASS = "";

    // initialize database
    public void initDb(JFrame parent) {
        try {
            Class.forName(JDBC);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Database Driver not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // create database if not exists
        try {
            Connection conn = DriverManager.getConnection(DBURL_B, USER, PASS);
            Statement st = conn.createStatement();
            st.executeUpdate("CREATE DATABSE IF NOT EXISTS " + DBNAME);
            st.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error creating DB:\n" + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
        // create tables if not exists
        try {
            Connection conn = DriverManager.getConnection(DBURL, USER, PASS);
            Statement st = conn.createStatement();
            st.executeUpdate("CREATE TABLE IF NOT EXISTS orders (order_id INT AUTO_INCREMENT PRIMARY KEY, customer VARCHAR(200), phone VARCHAR(50), address TEXT, product VARCHAR(150), quantity INT, unit_price DOUBLE, total DOUBLE, payment VARCHAR(50), delivery TINYINT(1), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            st.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error creating tables:\n" + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // insert order
    public void inOrder(JFrame parent, String orderId, String customer, String phone, String address, String product, int qty, String unitTxt, String payment, boolean delivery) {
        double unit;
        try {
            unit = Double.parseDouble(unitTxt);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Invalid unit price!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        double total = qty * unit;

        // comfirm
        int confirm = JOptionPane.showConfirmDialog(parent, "Confirm order?\n\nCustomer: " + customer + "\nPhone: " + phone + "\nProduct: " + product + "\nQuantity: " + qty + "\nUnit: RM " + unit + "\nTotal: RM " + total, "Confirm Order", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = DriverManager.getConnection(DBURL, USER, PASS);
            PreparedStatement ps;
            if (orderId != null && orderId.trim().length() > 0) {
                ps = conn.prepareStatement("INSERT INTO orders(order_id, customer, phone, address, product, quantity, unit_price, total, payment, delivery) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?");
                ps.setInt(1, Integer.parseInt(orderId));
                ps.setString(2, customer);
                ps.setString(3, phone);
                ps.setString(4, address);
                ps.setString(5, product);
                ps.setInt(6, qty);
                ps.setDouble(7, unit);
                ps.setDouble(8, total);
                ps.setString(9, payment);
                ps.setInt(10, delivery ? 1 : 0);
            } else {
                ps = conn.prepareStatement("INSERT INTO orders(customer, phone, address, product, quantity, unit_price, total, payment, delivery) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, customer);
                ps.setString(2, phone);
                ps.setString(3, address);
                ps.setString(4, product);
                ps.setInt(5, qty);
                ps.setDouble(6, unit);
                ps.setDouble(7, total);
                ps.setString(8, payment);
                ps.setInt(9, delivery ? 1 : 0);
            }
            ps.executeUpdate();
            JOptionPane.showMessageDialog(parent, "Order submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            ps.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error inserting order:\n" + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
