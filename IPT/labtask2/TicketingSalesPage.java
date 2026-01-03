import java.awt.*;
import javax.swing.*;

// Ticketing Sales Page
public class TicketingSalesPage extends JFrame {

    private JTextField nameField;
    private JTextField quantityField;
    private JTextField priceField;
    private JTextArea resultArea;

    public TicketingSalesPage() {
        setTitle("Ticketing Sales System - Sales Page");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Ticketing Sales System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Customer Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Quantity:"), gbc);

        gbc.gridx = 1;
        quantityField = new JTextField(20);
        formPanel.add(quantityField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Price Per Unit (RM):"), gbc);

        gbc.gridx = 1;
        priceField = new JTextField(20);
        formPanel.add(priceField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Result
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        resultPanel.add(new JLabel("Transaction Details:"), BorderLayout.NORTH);
        resultPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        add(resultPanel, BorderLayout.SOUTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton calculateButton = new JButton("Calculate Total");
        calculateButton.setBackground(new Color(34, 139, 34));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFocusPainted(false);
        calculateButton.addActionListener(e -> calculateTotal());

        JButton clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(255, 165, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearFields());

        JButton backButton = new JButton("Back to Menu");
        backButton.setBackground(new Color(70, 130, 180));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> {
            dispose();
            new MainMenuPage();
        });

        JButton exitButton = new JButton("Exit");
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(backButton);
        buttonPanel.add(exitButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        setVisible(true);
    }

    // Calculate total price
    private void calculateTotal() {
        try {
            String name = nameField.getText().trim();
            String quantityText = quantityField.getText().trim();
            String priceText = priceField.getText().trim();

            if (
                name.isEmpty() || quantityText.isEmpty() || priceText.isEmpty()
            ) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            int quantity = Integer.parseInt(quantityText);
            double pricePerUnit = Double.parseDouble(priceText);

            if (quantity <= 0 || pricePerUnit <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantity and price must be positive numbers!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            double totalPrice = quantity * pricePerUnit;

            resultArea.setText("");
            resultArea.append("========================================\n");
            resultArea.append("         TICKET PURCHASE RECEIPT        \n");
            resultArea.append("========================================\n");
            resultArea.append("Customer Name  : " + name + "\n");
            resultArea.append("Quantity       : " + quantity + " ticket(s)\n");
            resultArea.append(
                "Price Per Unit : RM " +
                    String.format("%.2f", pricePerUnit) +
                    "\n"
            );
            resultArea.append("----------------------------------------\n");
            resultArea.append(
                "TOTAL PRICE    : RM " +
                    String.format("%.2f", totalPrice) +
                    "\n"
            );
            resultArea.append("========================================\n");

            JOptionPane.showMessageDialog(
                this,
                "Total calculated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers for quantity and price!",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Clear all fields
    private void clearFields() {
        nameField.setText("");
        quantityField.setText("");
        priceField.setText("");
        resultArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicketingSalesPage());
    }
}
