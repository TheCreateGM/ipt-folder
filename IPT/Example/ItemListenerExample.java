import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class ItemListenerExample extends JFrame implements ItemListener, ActionListener {
    
    // Components
    private JComboBox<String> drinkComboBox;
    private JCheckBox lunchCheckBox;
    private JCheckBox teaBreakCheckBox;
    private JLabel resultLabel;
    
    public ItemListenerExample() {
        // Set up the main window
        setTitle("ItemListener Example 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create drink selection panel
        JPanel drinkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel drinkLabel = new JLabel("Select Drink");
        drinkLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Create dropdown with drinks
        String[] drinks = {"Select a Drink", "Tea", "Coffee", "Water", "Juice"};
        drinkComboBox = new JComboBox<>(drinks);
        drinkComboBox.addItemListener(this);
        
        drinkPanel.add(drinkLabel);
        drinkPanel.add(Box.createVerticalStrut(10));
        
        // Create meal selection panel
        JPanel mealPanel = new JPanel();
        mealPanel.setLayout(new BoxLayout(mealPanel, BoxLayout.Y_AXIS));
        mealPanel.setBorder(BorderFactory.createTitledBorder("Select Meal"));
        
        // Create checkboxes
        lunchCheckBox = new JCheckBox("Lunch");
        teaBreakCheckBox = new JCheckBox("Tea Break");
        
        // Add item listeners to checkboxes
        lunchCheckBox.addItemListener(this);
        teaBreakCheckBox.addItemListener(this);
        
        mealPanel.add(lunchCheckBox);
        mealPanel.add(teaBreakCheckBox);
        
        // Create result label
        resultLabel = new JLabel("Please make your selection.");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Add components to main panel
        mainPanel.add(drinkLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(drinkComboBox);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(mealPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(resultLabel);
        
        // Add main panel to frame
        add(mainPanel, BorderLayout.CENTER);
        
        // Make window visible
        setVisible(true);
    }
    
    // Handle item state changes (for both combo box and checkboxes)
    @Override
    public void itemStateChanged(ItemEvent e) {
        updateResult();
    }
    
    // Handle action events (not used in this example but required by ActionListener)
    @Override
    public void actionPerformed(ActionEvent e) {
        updateResult();
    }
    
    // Update the result label based on current selections
    private void updateResult() {
        StringBuilder result = new StringBuilder();
        
        // Get selected meals
        String meals = "";
        if (lunchCheckBox.isSelected() && teaBreakCheckBox.isSelected()) {
            meals = "Lunch, Tea Break";
        } else if (lunchCheckBox.isSelected()) {
            meals = "Lunch";
        } else if (teaBreakCheckBox.isSelected()) {
            meals = "Tea Break";
        }
        
        // Get selected drink
        String selectedDrink = (String) drinkComboBox.getSelectedItem();
        String drink = "";
        if (selectedDrink != null && !selectedDrink.equals("Select a Drink")) {
            drink = selectedDrink;
        }
        
        // Build result string
        if (!meals.isEmpty() || !drink.isEmpty()) {
            result.append("You selected: ");
            if (!meals.isEmpty()) {
                result.append(meals);
            }
            if (!meals.isEmpty() && !drink.isEmpty()) {
                result.append(" | Drink: ");
            } else if (!drink.isEmpty()) {
                result.append("Drink: ");
            }
            if (!drink.isEmpty()) {
                result.append(drink);
            }
        } else {
            result.append("Please make your selection.");
        }
        
        resultLabel.setText(result.toString());
    }
    
    // Main method to run the application
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and run the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new ItemListenerExample();
        });
    }
}