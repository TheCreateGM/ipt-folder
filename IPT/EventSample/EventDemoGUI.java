import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.sound.sampled.*;
import java.io.File;

public class EventDemoGUI extends JFrame {
    // GUI components
    private JButton actionButton;
    private JCheckBox itemCheckbox;
    private JPanel mousePanel;
    private JTextField keyTextField;
    private JLabel messageLabel, mouseLabel, keyLabel, iconLabel;
    
    // Resources
    private ImageIcon icon;
    private Clip soundClip;
    
    // Colors and fonts for creativity
    private Color[] colors = {Color.LIGHT_GRAY, Color.CYAN, Color.PINK, Color.YELLOW, Color.GREEN};
    private Font[] fonts = {
        new Font("Arial", Font.PLAIN, 14),
        new Font("Arial", Font.BOLD, 18),
        new Font("Arial", Font.ITALIC, 16)
    };
    private int colorIndex = 0, fontIndex = 0;

    public EventDemoGUI() {
        setupWindow();
        loadResources();
        createComponents();
        addEventListeners();
        setVisible(true);
    }

    private void setupWindow() {
        setTitle("Java Event Demo Program");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void loadResources() {
        // Load icon
        try {
            icon = new ImageIcon("item/icon.png");
            Image img = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            icon = new ImageIcon(img);
        } catch (Exception e) {
            icon = null;
        }
        
        // Load sound
        try {
            File soundFile = new File("item/sound.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
            soundClip = AudioSystem.getClip();
            soundClip.open(audioIn);
        } catch (Exception e) {
            soundClip = null;
        }
    }

    private void createComponents() {
        setLayout(new GridLayout(5, 1, 5, 5));

        // Title
        JLabel title = new JLabel("Java Events Demo", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        // 1. ActionEvent - Button
        JPanel actionPanel = new JPanel();
        actionPanel.setBorder(BorderFactory.createTitledBorder("1. ActionEvent"));
        actionPanel.setBackground(new Color(173, 216, 230));
        
        actionButton = new JButton("Click Me!");
        messageLabel = new JLabel("Click button for message & sound", JLabel.CENTER);
        
        actionPanel.add(actionButton);
        actionPanel.add(messageLabel);
        add(actionPanel);

        // 2. ItemEvent - Checkbox
        JPanel itemPanel = new JPanel();
        itemPanel.setBorder(BorderFactory.createTitledBorder("2. ItemEvent"));
        itemPanel.setBackground(new Color(144, 238, 144));
        
        itemCheckbox = new JCheckBox("Show Icon");
        iconLabel = new JLabel("☐ No icon", JLabel.CENTER);
        iconLabel.setPreferredSize(new Dimension(200, 60));
        iconLabel.setBackground(Color.WHITE);
        iconLabel.setOpaque(true);
        iconLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        itemPanel.add(itemCheckbox);
        itemPanel.add(iconLabel);
        add(itemPanel);

        // 3. MouseEvent - Panel
        JPanel mouseSection = new JPanel();
        mouseSection.setBorder(BorderFactory.createTitledBorder("3. MouseEvent"));
        mouseSection.setBackground(Color.ORANGE);
        
        mousePanel = new JPanel();
        mousePanel.setPreferredSize(new Dimension(300, 40));
        mousePanel.setBackground(colors[0]);
        mousePanel.setBorder(BorderFactory.createTitledBorder("Click me!"));
        
        mouseLabel = new JLabel("Mouse info appears here", JLabel.CENTER);
        
        mouseSection.add(mousePanel);
        mouseSection.add(mouseLabel);
        add(mouseSection);

        // 4. KeyEvent - Text Field
        JPanel keyPanel = new JPanel();
        keyPanel.setBorder(BorderFactory.createTitledBorder("4. KeyEvent"));
        keyPanel.setBackground(Color.PINK);
        
        keyTextField = new JTextField("Type here!", 15);
        keyLabel = new JLabel("Key info appears here", JLabel.CENTER);
        keyLabel.setFont(fonts[0]);
        
        keyPanel.add(keyTextField);
        keyPanel.add(keyLabel);
        add(keyPanel);
    }

    private void addEventListeners() {
        // 1. ActionEvent - Button click
        actionButton.addActionListener(e -> {
            messageLabel.setText("Button clicked! 🎉");
            playSound();
            flashButton();
        });

        // 2. ItemEvent - Checkbox
        itemCheckbox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                if (icon != null) {
                    iconLabel.setIcon(icon);
                    iconLabel.setText("☑ Icon shown!");
                } else {
                    iconLabel.setText("☑ Icon shown! ⭐");
                }
                iconLabel.setForeground(Color.BLUE);
            } else {
                iconLabel.setIcon(null);
                iconLabel.setText("☐ No icon");
                iconLabel.setForeground(Color.BLACK);
            }
        });

        // 3. MouseEvent - Panel click and hover
        mousePanel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                // Change color on click
                colorIndex = (colorIndex + 1) % colors.length;
                mousePanel.setBackground(colors[colorIndex]);
                mouseLabel.setText("Clicked at: " + e.getX() + ", " + e.getY());
            }
            
            public void mouseEntered(MouseEvent e) {
                mousePanel.setBorder(BorderFactory.createTitledBorder("Mouse over me!"));
            }
            
            public void mouseExited(MouseEvent e) {
                mousePanel.setBorder(BorderFactory.createTitledBorder("Click me!"));
            }
        });

        // Track mouse movement
        mousePanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                mouseLabel.setText("Mouse at: " + e.getX() + ", " + e.getY());
            }
        });

        // 4. KeyEvent - Text field typing
        keyTextField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                // Change font style
                fontIndex = (fontIndex + 1) % fonts.length;
                keyLabel.setFont(fonts[fontIndex]);
                
                // Show key info
                keyLabel.setText("Key: " + KeyEvent.getKeyText(e.getKeyCode()));
                
                // Color based on key type
                if (Character.isLetter(e.getKeyChar())) {
                    keyLabel.setForeground(Color.BLUE);
                } else if (Character.isDigit(e.getKeyChar())) {
                    keyLabel.setForeground(Color.RED);
                } else {
                    keyLabel.setForeground(Color.GREEN);
                }
            }
        });
    }

    private void playSound() {
        try {
            if (soundClip != null) {
                soundClip.setFramePosition(0);
                soundClip.start();
            } else {
                Toolkit.getDefaultToolkit().beep();
            }
        } catch (Exception e) {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    private void flashButton() {
        Timer timer = new Timer(200, e -> actionButton.setBackground(null));
        timer.setRepeats(false);
        actionButton.setBackground(Color.YELLOW);
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EventDemoGUI());
    }
}