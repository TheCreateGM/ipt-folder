import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import javax.swing.border.EmptyBorder; // Used for adding padding to the main panel

/**
 * A robust, beginner-friendly Java Swing program to demonstrate four common event types:
 * ActionEvent, ItemEvent, MouseEvent, and KeyEvent, along with creative elements.
 *
 * ==============================================================================
 *  IMPORTANT: For this program to work, you MUST place two files in the
 *  same directory as your .java file before you compile and run it:
 *  1. An image file named "icon.png"
 *  2. A sound file named "sound.wav"
 * ==============================================================================
 */
public class EventsAll
    extends JFrame
    implements ActionListener, ItemListener, MouseListener, KeyListener {

    // --- GUI Component Declarations ---
    // We declare them here so they can be accessed from any method in the class.
    private final JButton actionButton;
    private final JCheckBox itemCheckBox;
    private final JLabel mouseEventLabel;
    private final JTextField keyEventTextField;

    private final JLabel actionResponseLabel;
    private final JLabel imageDisplayLabel;
    private final JLabel keyResponseLabel;
    private final ImageIcon displayIcon;

    /**
     * The constructor where the entire GUI is built.
     */
    public EventsAll() {
        // --- 1. Setup the Main Window (the JFrame) ---
        setTitle("Java Event Demonstrator");
        setSize(600, 450); // A comfortable size for all components
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // This centers the window on the screen

        // --- 2. Create the Main Panel and Set Its Layout ---
        // BEST PRACTICE: Instead of adding to the frame directly, add all components
        // to a main panel. This prevents many common display issues.
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 2, 15, 15)); // 4 rows, 2 columns, with 15px gaps
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15)); // Adds a nice padding around the window edges
        this.add(mainPanel); // Add the single main panel to the JFrame's content area.

        // --- 3. Create, Configure, and Add All Components to the Main Panel ---

        // == ROW 1: ActionEvent Demonstration ==
        actionButton = new JButton("Click for Sound (ActionEvent)");
        mainPanel.add(actionButton);
        actionResponseLabel = new JLabel(
            "Button events appear here.",
            SwingConstants.CENTER
        );
        mainPanel.add(actionResponseLabel);

        // == ROW 2: ItemEvent Demonstration ==
        itemCheckBox = new JCheckBox("Show Image (ItemEvent)");
        itemCheckBox.setHorizontalAlignment(SwingConstants.CENTER); // Center the text in its grid cell
        mainPanel.add(itemCheckBox);

        // Handle missing image file gracefully
        ImageIcon tempIcon = null;
        try {
            tempIcon = new ImageIcon("icon.png");
            // Check if image was loaded successfully
            if (tempIcon.getIconWidth() == -1) {
                tempIcon = null;
            }
        } catch (Exception ex) {
            System.err.println("Warning: icon.png not found");
        }
        displayIcon = tempIcon;

        imageDisplayLabel = new JLabel();
        imageDisplayLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(imageDisplayLabel);

        // == ROW 3: MouseEvent Demonstration ==
        mouseEventLabel = new JLabel(
            "Click in this area! (MouseEvent)",
            SwingConstants.CENTER
        );
        mouseEventLabel.setOpaque(true); // REQUIRED for setBackground to have a visible effect on a JLabel
        mouseEventLabel.setBackground(Color.CYAN);
        mouseEventLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        mainPanel.add(mouseEventLabel);
        // Add an empty label as a placeholder to keep the grid looking perfectly aligned.
        mainPanel.add(
            new JLabel(
                "<- Mouse events change this label.",
                SwingConstants.CENTER
            )
        );

        // == ROW 4: KeyEvent Demonstration ==
        keyEventTextField = new JTextField("Type here! (KeyEvent)");
        mainPanel.add(keyEventTextField);
        keyResponseLabel = new JLabel(
            "Key events appear here.",
            SwingConstants.CENTER
        );
        mainPanel.add(keyResponseLabel);

        // --- 4. Register Event Listeners ---
        // This step tells our components which object will handle their events.
        // "this" means the current object (our EventsAll instance).
        actionButton.addActionListener(this);
        itemCheckBox.addItemListener(this);
        mouseEventLabel.addMouseListener(this);
        keyEventTextField.addKeyListener(this);

        // --- 5. Make the Window Visible ---
        // This should always be the last step in the constructor to ensure
        // all components are ready before being displayed.
        setVisible(true);
    }

    // --- Event Handler Methods ---
    // These methods are required by the interfaces we implemented.

    /**
     * Called automatically when an action is performed (e.g., button click).
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        actionResponseLabel.setText("Button Clicked!");
        playSound("sound.wav"); // Creative element: play sound
    }

    /**
     * Called automatically when an item's state changes (e.g., checkbox checked/unchecked).
     */
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (itemCheckBox.isSelected()) {
            if (displayIcon != null) {
                imageDisplayLabel.setIcon(displayIcon); // Creative element: show icon
            } else {
                imageDisplayLabel.setText("Image not found");
            }
        } else {
            imageDisplayLabel.setIcon(null); // Hide the icon
            imageDisplayLabel.setText(""); // Clear text
        }
    }

    /**
     * Called automatically when the mouse is clicked on a registered component.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        String coords = "Clicked at (" + e.getX() + ", " + e.getY() + ")";
        mouseEventLabel.setText(coords);

        // Creative element: change background to a random color
        int r = (int) (Math.random() * 256);
        int g = (int) (Math.random() * 256);
        int b = (int) (Math.random() * 256);
        mouseEventLabel.setBackground(new Color(r, g, b));
    }

    /**
     * Called automatically when a key is pressed in a registered component.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        // Creative element: update text label with the key that was pressed
        String keyText = "Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode());
        keyResponseLabel.setText(keyText);

        // Creative element: change font style and size dynamically
        int size = 12 + (int) (Math.random() * 10); // Random size from 12 to 21
        int style = (int) (Math.random() * 3); // 0=plain, 1=bold, 2=italic
        keyResponseLabel.setFont(new Font("Arial", style, size));
    }

    // --- Other required listener methods (can be left empty if not needed) ---
    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {
        // Bonus creative element: highlight the label when the mouse enters
        mouseEventLabel.setBackground(Color.YELLOW);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // Bonus creative element: revert the highlight when the mouse leaves
        mouseEventLabel.setBackground(Color.CYAN);
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    /**
     * A helper method to play a sound file.
     * @param soundFileName The name of the .wav sound file to be played.
     */
    public void playSound(String soundFileName) {
        try {
            File soundFile = new File(soundFileName);
            if (!soundFile.exists()) {
                actionResponseLabel.setText("Error: sound file not found!");
                return;
            }
            // The AudioInputStream is automatically closed by this try-with-resources statement.
            try (
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(
                    soundFile.getAbsoluteFile()
                )
            ) {
                Clip clip = AudioSystem.getClip();
                // Add a listener to close the clip when it finishes playing to prevent resource leaks.
                clip.addLineListener(event -> {
                    if (
                        event.getType() ==
                        javax.sound.sampled.LineEvent.Type.STOP
                    ) {
                        clip.close();
                    }
                });
                clip.open(audioIn);
                clip.start();
            }
        } catch (Exception ex) {
            System.err.println("Error playing sound: " + ex.getMessage());
            // Show a generic error because the problem could be a bad file format, not just a missing file.
            actionResponseLabel.setText("Error: Could not play sound!");
        }
    }

    /**
     * The main method that starts the entire application.
     */
    public static void main(String[] args) {
        // Swing GUIs should be created and updated on the Event Dispatch Thread (EDT).
        // SwingUtilities.invokeLater is the standard and safest way to do this.
        SwingUtilities.invokeLater(() -> new EventsAll());
    }
}
