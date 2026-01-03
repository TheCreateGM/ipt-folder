import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ItemListenerExample1 extends JFrame implements ItemListener {

    private JComboBox<String> drinkCB;
    private JCheckBox lunchCB;
    private JCheckBox teaBCB;
    private JLabel statusL;

    public ItemListenerExample1() {
        // Setup frame
        setTitle("ItemListener Example 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // Main panel
        JPanel mainP = new JPanel();
        mainP.setLayout(new BoxLayout(mainP, BoxLayout.Y_AXIS));

        // Drink components
        JLabel drinkL = new JLabel("Select Drink");
        drinkL.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] drinks = { "Select a Drink", "Tea", "Coffee", "Juice" };
        drinkCB = new JComboBox<>(drinks);
        drinkCB.setAlignmentX(Component.LEFT_ALIGNMENT);
        drinkCB.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, drinkCB.getPreferredSize().height)
        );

        // Meal panel
        JPanel mealP = new JPanel();
        mealP.setLayout(new BoxLayout(mealP, BoxLayout.Y_AXIS));
        mealP.setBorder(BorderFactory.createTitledBorder("Select Meal"));
        mealP.setAlignmentX(Component.LEFT_ALIGNMENT);

        lunchCB = new JCheckBox("Lunch");
        teaBCB = new JCheckBox("Tea Break");

        mealP.add(lunchCB);
        mealP.add(teaBCB);

        // Status label
        statusL = new JLabel("Please make your selection.");
        statusL.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Add components to main panel
        mainP.add(drinkL);
        mainP.add(drinkCB);
        mainP.add(Box.createRigidArea(new Dimension(0, 5)));
        mainP.add(mealP);
        mainP.add(Box.createRigidArea(new Dimension(0, 5)));
        mainP.add(statusL);

        // Add main panel to frame
        add(mainP);

        // Register listeners
        drinkCB.addItemListener(this);
        lunchCB.addItemListener(this);
        teaBCB.addItemListener(this);

        // Finalize frame
        pack();
        setMinimumSize(new Dimension(250, 200));
        setLocationRelativeTo(null); // Center frame
        setVisible(true);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        StringBuilder mealSelect = new StringBuilder();

        // Check meals
        if (lunchCB.isSelected()) {
            mealSelect.append("Lunch");
        }
        if (teaBCB.isSelected()) {
            if (mealSelect.length() > 0) {
                mealSelect.append(", ");
            }
            mealSelect.append("Tea Break");
        }

        String drinkSelect = "";
        // Check drink
        if (drinkCB.getSelectedIndex() > 0) {
            drinkSelect = "Drinks: " + drinkCB.getSelectedItem();
        }

        // Build status message
        if (mealSelect.length() == 0 && drinkSelect.isEmpty()) {
            statusL.setText("Please make your selection.");
        } else {
            String statusT = "You selected: ";
            boolean hasMeal = mealSelect.length() > 0;
            boolean hasDrink = !drinkSelect.isEmpty();

            if (hasMeal) {
                statusT += mealSelect.toString();
            }

            if (hasDrink) {
                if (hasMeal) {
                    statusT += " | ";
                }
                statusT += drinkSelect;
            }
            statusL.setText(statusT);
        }
    }

    public static void main(String[] args) {
        // Run GUI on EDT
        SwingUtilities.invokeLater(
            new Runnable() {
                public void run() {
                    new ItemListenerExample1();
                }
            }
        );
    }
}
