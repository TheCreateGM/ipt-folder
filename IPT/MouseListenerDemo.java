import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseListenerDemo extends JFrame {
    // input variable`
    CirclePanel circlePanel;
    JLabel lblStatus;

    public MouseListenerDemo() {
        setTitle("Mouse Listener Demo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        // circle panel
        circlePanel = new CirclePanel();
        lblStatus = new JLabel("Try to catch the circle with your mouse!", JLabel.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 14));
        add(circlePanel, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);
        setVisible(true);
    }

    // circle panel with mouse event
    class CirclePanel extends JPanel implements MouseListener {
        int x = 200, y = 120, r = 50;
        Color circleColor = Color.RED;
        public CirclePanel() {
            addMouseListener(this);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(circleColor);
            g.fillOval(x, y, r*2, r*2);
        }

        // mouse method
        @Override
        public void mouseClicked(MouseEvent e) {
            int mx = e.getX();
            int my = e.getY();
            double distance = Math.sqrt(Math.pow(mx - (x + r), 2) + Math.pow(my - (y + r), 2));
            if (distance <= r) {
                lblStatus.setText("You caught the circle!");
            }
            else {
                lblStatus.setText("Missed! Try again.");
            }
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            circleColor = Color.GREEN;
            repaint();
            lblStatus.setText("Mouse Entered Panel");
        }

        @Override
        public void mouseExited(MouseEvent e) {
            circleColor = Color.RED;
            repaint();
            lblStatus.setText("Mouse Exited Panel");
        }

        @Override
        public void mousePressed(MouseEvent e) {
            lblStatus.setText("Mouse Pressed");
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            lblStatus.setText("Mouse Released");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MouseListenerDemo demo = new MouseListenerDemo();
            demo.setVisible(true);
        });
    }
}
