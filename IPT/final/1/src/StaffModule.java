import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StaffModule extends JFrame {
    private JTextField nameField;
    private JTextField positionField;
    private JButton addButton;
    private JButton viewButton;

    public StaffModule() {
        setTitle("Staff Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Position:"));
        positionField = new JTextField();
        inputPanel.add(positionField);

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add Staff");
        viewButton = new JButton("View Staff");
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStaff();
            }
        });

        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewStaff();
            }
        });
    }

    private void addStaff() {
        String name = nameField.getText();
        String position = positionField.getText();

        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "INSERT INTO staff (name, position) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, position);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Staff added successfully.");
            nameField.setText("");
            positionField.setText("");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding staff.");
        }
    }
    
    private void viewStaff() {
        JFrame viewFrame = new JFrame("Staff List");
        viewFrame.setSize(600, 400);
        JTextArea staffArea = new JTextArea();
        staffArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(staffArea);
        viewFrame.add(scrollPane);
        
        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "SELECT * FROM staff";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            StringBuilder staffList = new StringBuilder();
            while (rs.next()) {
                staffList.append("ID: ").append(rs.getInt("id"))
                         .append(", Name: ").append(rs.getString("name"))
                         .append(", Position: ").append(rs.getString("position"))
                         .append("\n");
            }
            staffArea.setText(staffList.toString());
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving staff list.");
        }
        viewFrame.setVisible(true);
    }
    
}
