import java.awt.*;
import java.awt.event.ActionEvent; // Import ActionEvent
import java.awt.event.ActionListener; // Import ActionListener
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalLookAndFeel; // For Metal L&F

class LoginForm extends JFrame implements ActionListener {

    JTextField txtUsername;
    JPasswordField txtPassword; // Use JPasswordField for masked input
    JButton btnLogin, btnCancel;

    LoginForm() {
        // Attempt to set the Metal Look and Feel for a classic look
        try {
            UIManager.setLookAndFeel(new MetalLookAndFeel());
            SwingUtilities.updateComponentTreeUI(this); // Apply the new look and feel
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        // Frame setup
        setTitle("Login Form");
        // Set initial size, but allow it to be resizable
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Standard closing operation
        setLocationRelativeTo(null); // Center the frame
        // Use BorderLayout for better control over component placement and resizing
        setLayout(new BorderLayout(10, 10)); // Add some spacing between components
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20)); // Add padding

        // Components
        // Use a JPanel with BorderLayout for input fields to allow better scaling
        JPanel inputPanel = new JPanel(new GridBagLayout()); // Use GridBagLayout for flexible arrangement
        inputPanel.setOpaque(false); // Make panel transparent to show background

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Padding between components
        gbc.fill = GridBagConstraints.HORIZONTAL; // Fill horizontally

        JLabel lblUsername = new JLabel("Username:");
        txtUsername = new JTextField(20);
        JLabel lblPassword = new JLabel("Password:");
        txtPassword = new JPasswordField(20);
        txtPassword.setEchoChar('*'); // Mask password

        // Add username label and text field
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0; // Label takes minimum horizontal space
        inputPanel.add(lblUsername, gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Text field takes remaining horizontal space
        inputPanel.add(txtUsername, gbc);

        // Add password label and text field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        inputPanel.add(lblPassword, gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        inputPanel.add(txtPassword, gbc);

        // Buttons
        btnLogin = new JButton("Login");
        btnCancel = new JButton("Cancel");

        // Style buttons for a more classic look
        // The putClientProperty is not standard for JButtons and might not have the intended effect.
        // If specific styling is desired, consider using UIManager properties or custom painters.
        // btnLogin.putClientProperty("JSlider.isFilled", Boolean.TRUE);
        // btnCancel.putClientProperty("JSlider.isFilled", Boolean.TRUE);

        // Panel for buttons to control their layout
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 0)
        );
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnCancel);

        // Add panels/components to the frame
        add(inputPanel, BorderLayout.CENTER); // Input panel in the center
        add(buttonPanel, BorderLayout.SOUTH); // Button panel at the bottom

        // Add action listeners
        btnLogin.addActionListener(this);
        btnCancel.addActionListener(this);

        // Allow pressing Enter to login
        getRootPane().setDefaultButton(btnLogin);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword()); // Get password as String

            // Basic validation (replace with actual authentication)
            if (username.equals("admin") && password.equals("password")) {
                System.out.println("Login successful!");
                dispose(); // Close login form on successful login
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
                );
                txtUsername.setText(""); // Clear fields
                txtPassword.setText("");
            }
        } else if (e.getSource() == btnCancel) {
            dispose(); // Close the frame
        }
    }

    public static void main(String[] args) {
        // Use SwingUtilities.invokeLater for thread-safe GUI creation
        SwingUtilities.invokeLater(LoginForm::new);
    }
}
