import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class BookRegistrationSystem extends JFrame {

    // Components declaration
    private JTextField bookIdField, titleField, authorField, priceField, yearField;
    private JTextArea descriptionArea;
    private JComboBox<String> categoryCombo;
    private JRadioButton newCondition, usedCondition;
    private JCheckBox availableCheck;
    private ButtonGroup conditionGroup;

    public BookRegistrationSystem() {
        setTitle("SMO Bookstore - Book Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create main panels
        JPanel mainPanel = createMainPanel();
        JPanel buttonPanel = createButtonPanel();

        // Add panels to frame
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Basic Information Panel
        JPanel basicInfoPanel = createBasicInfoPanel();

        // Additional Information Panel
        JPanel additionalInfoPanel = createAdditionalInfoPanel();

        // Description Panel
        JPanel descriptionPanel = createDescriptionPanel();

        mainPanel.add(basicInfoPanel);
        mainPanel.add(additionalInfoPanel);
        mainPanel.add(descriptionPanel);

        return mainPanel;
    }

    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Basic Information"));

        // Initialize text fields
        bookIdField = new JTextField(15);
        titleField = new JTextField(15);
        authorField = new JTextField(15);
        priceField = new JTextField(15);

        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Author:"));
        panel.add(authorField);
        panel.add(new JLabel("Price ($):"));
        panel.add(priceField);

        return panel;
    }

    private JPanel createAdditionalInfoPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(
            BorderFactory.createTitledBorder("Additional Information")
        );

        // Category combo box
        String[] categories = {
            "Fiction",
            "Non-Fiction",
            "Science",
            "Technology",
            "History",
            "Biography",
        };
        categoryCombo = new JComboBox<>(categories);

        // Publication year
        yearField = new JTextField(10);

        // Book condition radio buttons
        newCondition = new JRadioButton("New", true);
        usedCondition = new JRadioButton("Used");
        conditionGroup = new ButtonGroup();
        conditionGroup.add(newCondition);
        conditionGroup.add(usedCondition);

        // Available checkbox
        availableCheck = new JCheckBox("Available", true);

        panel.add(new JLabel("Category:"));
        panel.add(categoryCombo);
        panel.add(Box.createHorizontalStrut(20));
        panel.add(new JLabel("Publication Year:"));
        panel.add(yearField);
        panel.add(Box.createHorizontalStrut(20));
        panel.add(new JLabel("Condition:"));
        panel.add(newCondition);
        panel.add(usedCondition);
        panel.add(Box.createHorizontalStrut(20));
        panel.add(availableCheck);

        return panel;
    }

    private JPanel createDescriptionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Description"));

        descriptionArea = new JTextArea(4, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton saveButton = new JButton("Save");
        JButton clearButton = new JButton("Clear");
        JButton exitButton = new JButton("Exit");

        // Save button action
        saveButton.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    saveBookDetails();
                }
            }
        );

        // Clear button action
        clearButton.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    clearFields();
                }
            }
        );

        // Exit button action
        exitButton.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.exit(0);
                }
            }
        );

        panel.add(saveButton);
        panel.add(clearButton);
        panel.add(exitButton);

        return panel;
    }

    private void saveBookDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Book Details:\n\n");
        details.append("Book ID: ").append(bookIdField.getText()).append("\n");
        details.append("Title: ").append(titleField.getText()).append("\n");
        details.append("Author: ").append(authorField.getText()).append("\n");
        details
            .append("Category: ")
            .append(categoryCombo.getSelectedItem())
            .append("\n");
        details.append("Price: $").append(priceField.getText()).append("\n");
        details
            .append("Publication Year: ")
            .append(yearField.getText())
            .append("\n");
        details
            .append("Condition: ")
            .append(newCondition.isSelected() ? "New" : "Used")
            .append("\n");
        details
            .append("Available: ")
            .append(availableCheck.isSelected() ? "Yes" : "No")
            .append("\n");
        details
            .append("Description: ")
            .append(descriptionArea.getText())
            .append("\n");

        JOptionPane.showMessageDialog(
            this,
            details.toString(),
            "Book Saved",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void clearFields() {
        bookIdField.setText("");
        titleField.setText("");
        authorField.setText("");
        priceField.setText("");
        yearField.setText("");
        descriptionArea.setText("");
        categoryCombo.setSelectedIndex(0);
        newCondition.setSelected(true);
        availableCheck.setSelected(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            new Runnable() {
                @Override
                public void run() {
                    try {
                        UIManager.setLookAndFeel(
                            UIManager.getSystemLookAndFeelClassName()
                        );
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    new BookRegistrationSystem();
                }
            }
        );
    }
}
