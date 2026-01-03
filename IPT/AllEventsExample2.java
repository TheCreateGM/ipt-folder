import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

public class AllEventsExample2 {

    public static void main(String[] args) {
        // Create the main window (JFrame)
        JFrame frame = new JFrame("Event Handling Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        // Use a layout manager to arrange components vertically
        frame.setLayout(new GridLayout(5, 1, 10, 10));

        // --- 1. ActionEvent Example (JButton) ---
        JButton button = new JButton("Click for ActionEvent");
        button.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // This is the RESPONSE when the button is clicked
                    System.out.println("ActionEvent: Button was clicked!");
                }
            }
        );

        // --- 2. ItemEvent Example (JCheckBox) ---
        JCheckBox checkBox = new JCheckBox("Check/Uncheck for ItemEvent");
        checkBox.addItemListener(
            new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    // This is the RESPONSE when the checkbox state changes
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        System.out.println(
                            "ItemEvent: Checkbox is now CHECKED."
                        );
                    } else {
                        System.out.println(
                            "ItemEvent: Checkbox is now UNCHECKED."
                        );
                    }
                }
            }
        );

        // --- 3. MouseEvent Example (JPanel) ---
        JPanel mousePanel = new JPanel();
        mousePanel.setBackground(Color.LIGHT_GRAY); // Make the panel visible
        // Add a label inside the panel to guide the user
        mousePanel.add(new JLabel("Move or Click Mouse here for MouseEvent"));
        mousePanel.addMouseListener(
            new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    // This is a RESPONSE to a mouse click
                    System.out.println(
                        "MouseEvent: Mouse was clicked inside the panel."
                    );
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    // This is a RESPONSE when the mouse enters the panel's area
                    System.out.println("MouseEvent: Mouse entered the panel.");
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    // This is a RESPONSE when the mouse leaves the panel's area
                    System.out.println("MouseEvent: Mouse exited the panel.");
                }

                // These methods are required but not used in this simple demo
                @Override
                public void mousePressed(MouseEvent e) {}

                @Override
                public void mouseReleased(MouseEvent e) {}
            }
        );

        // --- 4. KeyEvent Example (JTextField) ---
        JTextField textField = new JTextField();
        textField.addKeyListener(
            new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {
                    // This is the RESPONSE when a key is typed
                    System.out.println(
                        "KeyEvent: You typed character '" + e.getKeyChar() + "'"
                    );
                }

                // These methods are required but not used in this simple demo
                @Override
                public void keyPressed(KeyEvent e) {}

                @Override
                public void keyReleased(KeyEvent e) {}
            }
        );

        // Add a label for the text field
        JLabel keyLabel = new JLabel(
            "Type in this box for KeyEvent:",
            SwingConstants.CENTER
        );

        // Add all components to the frame
        frame.add(button);
        frame.add(checkBox);
        frame.add(mousePanel);
        frame.add(keyLabel);
        frame.add(textField);

        // Make the window visible
        frame.setVisible(true);
    }
}
