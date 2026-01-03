import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class SimpleDrawingApp extends JFrame {
    private List<Point> points = new ArrayList<>();
    private Color currentColor = Color.BLACK;
    private JPanel drawingPanel;
    
    public SimpleDrawingApp() {
        setTitle("Simple Drawing App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Create drawing panel
        drawingPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                   RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw all points
                g2d.setColor(currentColor);
                for (int i = 0; i < points.size() - 1; i++) {
                    Point p1 = points.get(i);
                    Point p2 = points.get(i + 1);
                    g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
                }
            }
        };
        
        drawingPanel.setBackground(Color.WHITE);
        
        // Add mouse listeners for drawing
        drawingPanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                points.add(e.getPoint());
                drawingPanel.repaint();
            }
        });
        
        drawingPanel.addMouseListener(new MouseAdapter() {
            public void mouseReleased(MouseEvent e) {
                points.add(null); // Add null to indicate line break
            }
        });
        
        // Create color buttons
        JPanel buttonPanel = new JPanel();
        String[] colors = {"Black", "Red", "Green", "Blue", "Clear All"};
        for (String color : colors) {
            JButton button = new JButton(color);
            button.addActionListener(e -> {
                switch (color) {
                    case "Black": currentColor = Color.BLACK; break;
                    case "Red": currentColor = Color.RED; break;
                    case "Green": currentColor = Color.GREEN; break;
                    case "Blue": currentColor = Color.BLUE; break;
                    case "Clear All": 
                        points.clear(); 
                        drawingPanel.repaint(); 
                        break;
                }
            });
            buttonPanel.add(button);
        }
        
        // Add components to frame
        setLayout(new BorderLayout());
        add(drawingPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleDrawingApp app = new SimpleDrawingApp();
            app.setVisible(true);
        });
    }
}