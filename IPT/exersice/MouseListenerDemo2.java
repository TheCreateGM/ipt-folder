package exersice;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class MouseListenerDemo2 extends JFrame {

    // Variables
    CirclePanel circlePanel;
    JLabel lblStatus;

    public MouseListenerDemo2() {
        setTitle("Mouse Listener Demo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        // circle panel
        circlePanel = new CirclePanel();
        lblStatus = new JLabel("Click the circle to move it!", JLabel.CENTER);
        lblStatus.setFont(new Font("Arial", Font.BOLD, 14));
        add(circlePanel, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);
        setVisible(true);
    }

    // Circle panel with mouse events
    class CirclePanel extends JPanel implements MouseListener {

        int x = 200,
            y = 120,
            r = 50;
        Color circleColor = Color.RED;
        private Random random = new Random();

        public CirclePanel() {
            addMouseListener(this);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(circleColor);
            g.fillOval(x, y, r * 2, r * 2);
        }

        // Mouse methods
        @Override
        public void mouseClicked(MouseEvent e) {
            // Check if click is inside circle
            int centerX = x + r;
            int centerY = y + r;
            // Use squared distances to avoid sqrt
            double distanceSq =
                Math.pow(e.getX() - centerX, 2) +
                Math.pow(e.getY() - centerY, 2);

            if (distanceSq <= r * r) {
                // Move circle to a random position
                int maxX = getWidth() - (r * 2);
                int maxY = getHeight() - (r * 2);

                // Check for valid bounds
                if (maxX > 0 && maxY > 0) {
                    x = random.nextInt(maxX);
                    y = random.nextInt(maxY);
                }

                // Change circle to one of 5 random colors
                Color[] colors = {
                    Color.BLUE,
                    Color.CYAN,
                    Color.GREEN,
                    Color.YELLOW,
                    Color.MAGENTA,
                };
                int index = random.nextInt(colors.length);
                circleColor = colors[index];

                repaint();
                lblStatus.setText("The circle moved!");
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
            MouseListenerDemo2 demo = new MouseListenerDemo2();
            demo.setVisible(true);
        });
    }
}
