import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EventsApp {

    // main method
    public static void main(String[] args) {
        // main window
        JFrame f = new JFrame("Events App");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(400, 300);
        // grid layout
        f.setLayout(new GridLayout(5, 1, 10, 10));

        // Button
        JButton btn = new JButton("Click Me");
        btn.addActionListener(e -> System.out.println("Button clicked!"));

        // Checkbox
        JCheckBox cb = new JCheckBox("Check Me");
        cb.addItemListener(
            new ItemListener() {
                @Override
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        System.out.println("Checkbox selected!");
                    } else {
                        System.out.println("Checkbox deselected!");
                    }
                }
            }
        );

        // Mouse panel
        JPanel mPanel = new JPanel();
        mPanel.setBackground(Color.LIGHT_GRAY);
        mPanel.add(new JLabel("Mouse Panel"));
        mPanel.addMouseListener(
            new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    System.out.println("Mouse clicked!");
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    System.out.println("Mouse entered!");
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    System.out.println("Mouse exited!");
                }
            }
        );

        // Text field
        JTextField tf = new JTextField("Type here");
        tf.addActionListener(e ->
            System.out.println("Text field action: " + tf.getText())
        );
        tf.addKeyListener(
            new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {
                    System.out.println("Key typed: " + e.getKeyChar());
                }

                @Override
                public void keyPressed(KeyEvent e) {}

                @Override
                public void keyReleased(KeyEvent e) {}
            }
        );

        // component
        f.add(btn);
        f.add(cb);
        f.add(mPanel);
        f.add(tf);

        f.setVisible(true);
    }
}
