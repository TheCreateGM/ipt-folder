import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AllEventsExample {

    public static void main(String[] args) {
        // Create main window
        JFrame frame = new JFrame("Event Handling Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(5, 1, 10, 10));

        // ActionEvent - Button
        JButton button = new JButton("Click for ActionEvent");
        button.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("ActionEvent: Button was clicked!");
                }
            }
        );

        // ItemEvent - CheckBox
        JCheckBox checkBox = new JCheckBox("Check/Uncheck for ItemEvent");
        checkBox.addItemListener(
            new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    String state;
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        state = "CHECKED";
                    } else {
                        state = "UNCHECKED";
                    }
                    System.out.println(
                        "ItemEvent: Checkbox is now " + state + "."
                    );
                }
            }
        );

        // MouseEvent - Panel
        JPanel mousePanel = new JPanel();
        mousePanel.setBackground(Color.LIGHT_GRAY);
        mousePanel.add(new JLabel("Move or Click Mouse here for MouseEvent"));
        mousePanel.addMouseListener(
            new MouseListener() {
                public void mouseClicked(MouseEvent e) {
                    System.out.println(
                        "MouseEvent: Mouse was clicked inside the panel."
                    );
                }

                public void mouseEntered(MouseEvent e) {
                    System.out.println("MouseEvent: Mouse entered the panel.");
                }

                public void mouseExited(MouseEvent e) {
                    System.out.println("MouseEvent: Mouse exited the panel.");
                }

                public void mousePressed(MouseEvent e) {
                    // Not used but required by MouseListener interface
                }

                public void mouseReleased(MouseEvent e) {
                    // Not used but required by MouseListener interface
                }
            }
        );

        // KeyEvent - TextField
        JTextField textField = new JTextField();
        textField.addKeyListener(
            new KeyListener() {
                public void keyTyped(KeyEvent e) {
                    System.out.println(
                        "KeyEvent: You typed character '" + e.getKeyChar() + "'"
                    );
                }

                public void keyPressed(KeyEvent e) {
                    // Not used but required by KeyListener interface
                }

                public void keyReleased(KeyEvent e) {
                    // Not used but required by KeyListener interface
                }
            }
        );

        JLabel keyLabel = new JLabel(
            "Type in this box for KeyEvent:",
            SwingConstants.CENTER
        );

        // Add components to frame
        frame.add(button);
        frame.add(checkBox);
        frame.add(mousePanel);
        frame.add(keyLabel);
        frame.add(textField);

        frame.setVisible(true);
    }
}
