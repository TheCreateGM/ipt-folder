import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class OrphanModule extends JFrame {
    private JTextField nameField;
    private JTextField ageField;
    private JTextArea detailsArea;
    private JButton addButton;
    private JButton viewButton;

    public OrphanModule() {
        setTitle("Orphan Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Details:"));
        detailsArea = new JTextArea(5, 20);
        inputPanel.add(new JScrollPane(detailsArea));

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add Orphan");
        viewButton = new JButton("View Orphans");
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addOrphan();
            }
        });

        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewOrphans();
            }
        });
    }

    private void addOrphan() {
        String name = nameField.getText();
        String ageText = ageField.getText();
        String details = detailsArea.getText();

        if (name.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Age are required.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
            return;
        }

        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "INSERT INTO orphans (name, age, details) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, details);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Orphan added successfully.");
            nameField.setText("");
            ageField.setText("");
            detailsArea.setText("");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding orphan."); 
        }
    }
    
    private void viewOrphans() {
        StringBuilder orphanList = new StringBuilder();
        try (Connection conn = DatabaseConfig.getConnection()) {
            String sql = "SELECT * FROM orphans";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                orphanList.append("ID: ").append(rs.getInt("id"))
                           .append(", Name: ").append(rs.getString("name"))
                           .append(", Age: ").append(rs.getInt("age"))
                           .append(", Details: ").append(rs.getString("details"))
                           .append("\n");
            }
            if (orphanList.length() == 0) {
                orphanList.append("No orphans found.");
            }
            JTextArea textArea = new JTextArea(orphanList.toString());
            textArea.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Orphan List", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving orphans.");
        }
    }
}
