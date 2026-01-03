import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class JimatBelanjaCalculator extends JFrame {

    private JTextField amountField;
    private JTextField discountField;
    private JTextField totalField;

    public JimatBelanjaCalculator() {
        setTitle("Jualan Murah - Jimat Belanja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        // Create main panel
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Title label
        JLabel title = new JLabel("Kedai Jimat Belanja");
        title.setBounds(120, 20, 200, 30);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title);

        // Amount input
        JLabel amountLabel = new JLabel("Jumlah Belian (RM):");
        amountLabel.setBounds(50, 70, 150, 25);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(200, 70, 150, 25);
        panel.add(amountField);

        // Discount output
        JLabel discountLabel = new JLabel("Diskaun:");
        discountLabel.setBounds(50, 110, 150, 25);
        panel.add(discountLabel);

        discountField = new JTextField();
        discountField.setBounds(200, 110, 150, 25);
        discountField.setEditable(false);
        panel.add(discountField);

        // Total payable output
        JLabel totalLabel = new JLabel("Jumlah Bayaran (RM):");
        totalLabel.setBounds(50, 150, 150, 25);
        panel.add(totalLabel);

        totalField = new JTextField();
        totalField.setBounds(200, 150, 150, 25);
        totalField.setEditable(false);
        panel.add(totalField);

        // Calculate button
        JButton calculateButton = new JButton("Kira Bayaran");
        calculateButton.setBounds(150, 200, 120, 30);
        panel.add(calculateButton);

        // Button action
        calculateButton.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    calculate();
                }
            }
        );

        add(panel);
    }

    private void calculate() {
        String input = amountField.getText();

        if (input.equals("")) {
            JOptionPane.showMessageDialog(this, "Sila masukkan jumlah belian.");
            return;
        }

        try {
            double amount = Double.parseDouble(input);

            if (amount < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Jumlah tidak boleh negatif."
                );
                return;
            }

            // Calculate discount
            double discountRate;
            if (amount >= 1000.0) {
                discountRate = 0.40;
            } else {
                discountRate = 0.15;
            }

            double finalTotal = amount * (1.0 - discountRate);

            // Display results
            int discountPercent = (int) (discountRate * 100);
            discountField.setText(discountPercent + "%");
            totalField.setText(String.format("%.2f", finalTotal));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Nilai tidak sah. Contoh: 1250.50"
            );
        }
    }

    public static void main(String[] args) {
        new JimatBelanjaCalculator().setVisible(true);
    }
}
