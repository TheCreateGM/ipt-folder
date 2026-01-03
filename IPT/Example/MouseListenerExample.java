import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseListenerExample extends JFrame implements MouseListener, MouseMotionListener {
    
    // Components
    private JLabel titleLabel;
    private JLabel statusLabel;
    private JPanel contentPanel;
    
    public MouseListenerExample() {
        // Set up the main window
        setTitle("Java Mouse Listener Example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Create title label
        titleLabel = new JLabel("Demo for the mouse event", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        titleLabel.setBackground(Color.YELLOW);
        titleLabel.setOpaque(true);
        
        // Create status label
        statusLabel = new JLabel("Move your mouse in this window to see events", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create content panel
        contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createLoweredBevelBorder());
        
        // Add mouse listeners to the content panel
        contentPanel.addMouseListener(this);
        contentPanel.addMouseMotionListener(this);
        
        // Also add listeners to the frame to catch all mouse events
        addMouseListener(this);
        addMouseMotionListener(this);
        
        // Add components to frame
        add(titleLabel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        
        // Make window visible
        setVisible(true);
    }
    
    // MouseListener methods
    @Override
    public void mouseClicked(MouseEvent e) {
        updateStatus("Mouse button is clicked at (" + e.getX() + ", " + e.getY() + ")");
        highlightTitle("Mouse clicked!");
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        updateStatus("Mouse button is being pressed at (" + e.getX() + ", " + e.getY() + ")");
        highlightTitle("Mouse pressed!");
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        updateStatus("Firstly, the mouse button is released and then, the mouse button is clicked");
        highlightTitle("Mouse released!");
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {
        updateStatus("Now, the mouse has entered the area of window");
        highlightTitle("Mouse entered!");
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        updateStatus("Mouse has left the area of window");
        highlightTitle("Mouse exited!");
    }
    
    // MouseMotionListener methods
    @Override
    public void mouseDragged(MouseEvent e) {
        updateStatus("Mouse is being dragged at (" + e.getX() + ", " + e.getY() + ")");
        highlightTitle("Mouse dragged!");
    }
    
    @Override
    public void mouseMoved(MouseEvent e) {
        updateStatus("Mouse moved to (" + e.getX() + ", " + e.getY() + ")");
        // Don't highlight title for simple mouse moves to avoid too much flashing
    }
    
    // Helper method to update status label
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
    
    // Helper method to temporarily highlight the title
    private void highlightTitle(String event) {
        titleLabel.setText("Demo for the mouse event - " + event);
        
        // Use a timer to reset the title after 1 second
        Timer timer = new Timer(1000, e -> {
            titleLabel.setText("Demo for the mouse event");
        });
        timer.setRepeats(false);
        timer.start();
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
            new MouseListenerExample();
        });
    }
}