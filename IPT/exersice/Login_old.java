package exersice;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Login_old extends JFrame implements ActionListener {

    // --- UI Components ---
    JTextField d = new JTextField(20);
    JPasswordField d1 = new JPasswordField(20);
    JButton e, e1;

    // --- Database Connection Details for XAMPP/MySQL ---
    // NOTE: Make sure your XAMPP MySQL server is running.
    // You need a database and a 'users' table.
    // Example SQL to create them:
    // CREATE DATABASE my_database;
    // USE my_database;
    // CREATE TABLE users (username VARCHAR(50) PRIMARY KEY, password VARCHAR(50));
    // INSERT INTO users (username, password) VALUES ('admin', '1234');
    private static final String DB_URL = "jdbc:mysql://localhost:3306/access";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = ""; // Default password for XAMPP is empty

    public Login_old() {
        JPanel b = new JPanel();
        b.setLayout(new GridLayout(4, 2, 10, 10));
        b.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel c = new JLabel("Username: ");
        JLabel c1 = new JLabel("Password: ");
        e = new JButton("Login");
        e.addActionListener(this);
        e1 = new JButton("Reset");
        e1.addActionListener(this);

        // Add components to panel
        b.add(c);
        b.add(d);
        b.add(c1);
        b.add(d1);
        b.add(e);
        b.add(e1);

        add(b);
        setTitle("Login Form - Haqote-Pad");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == e) {
            String username = d.getText().trim();
            String password = new String(d1.getPassword());

            // Check for empty fields
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in both username and password!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Check credentials against database
            // Use try-with-resources to ensure the connection is closed
            try (
                Connection conn = DriverManager.getConnection(
                    DB_URL,
                    DB_USER,
                    DB_PASSWORD
                )
            ) {
                String sql =
                    "SELECT * FROM login WHERE user = ? AND password = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    // Note: Storing passwords as plain text is insecure.
                    // Consider using hashing (e.g., bcrypt) in a real application.
                    pstmt.setString(2, password);

                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next()) {
                            // User found, login is successful
                            JOptionPane.showMessageDialog(
                                this,
                                "Login Successful!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                            this.dispose(); // Close login window
                            // new MenuPage(); // Open menu page (ensure this class exists)
                        } else {
                            // No matching user found
                            JOptionPane.showMessageDialog(
                                this,
                                "Invalid username or password!",
                                "Login Failed",
                                JOptionPane.ERROR_MESSAGE
                            );
                            d1.setText(""); // Clear password field for security
                        }
                    }
                }
            } catch (SQLException ex) {
                // Handle database errors (e.g., cannot connect, table doesn't exist)
                JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Database Connection Error",
                    JOptionPane.ERROR_MESSAGE
                );
                ex.printStackTrace(); // For debugging purposes
            }
        } else if (ae.getSource() == e1) {
            d.setText("");
            d1.setText("");
            d.requestFocus(); // Set focus back to username field
        }
    }

    public static void main(String[] args) {
        // Ensure the MySQL JDBC driver is available on the classpath.
        // You'll need to add the MySQL Connector/J JAR file to your project.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println(
                "MySQL JDBC Driver not found. Please add it to your project's classpath."
            );
            e.printStackTrace();
            return;
        }
        new Login_old();
    }
}
