package exersice;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;
import javax.swing.*;

public class KeyListenerGame2 extends JPanel implements KeyListener {

    // player position
    private int x = 50;
    private int y = 50;
    private final int SIZE = 50;

    // circle position and size
    private int circleX;
    private int circleY;
    private final int CIRCLE_SIZE = 30;

    // game state
    private int score = 0;
    private Random random;
    private boolean firstPaint = true;

    public static void main(String[] args) {
        // frame
        JFrame f = new JFrame("KeyListener Game - Move the Box");
        KeyListenerGame2 game = new KeyListenerGame2();
        // add key listener
        f.addKeyListener(game);
        f.add(game);

        // set frame
        f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        f.setVisible(true);

        // focus frame
        f.setFocusable(true);
        f.requestFocusInWindow();
    }

    // panel constructor
    public KeyListenerGame2() {
        setBackground(Color.WHITE);
        random = new Random();
    }

    // spawn a new circle
    private void spawnCircle() {
        circleX = random.nextInt(getWidth() - CIRCLE_SIZE);
        circleY = random.nextInt(getHeight() - CIRCLE_SIZE);
    }

    // check for collision
    private void checkCollision() {
        Rectangle playerBounds = new Rectangle(x, y, SIZE, SIZE);
        Rectangle circleBounds = new Rectangle(
            circleX,
            circleY,
            CIRCLE_SIZE,
            CIRCLE_SIZE
        );
        if (playerBounds.intersects(circleBounds)) {
            score++;
            spawnCircle();
        }
    }

    // draw components
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // spawn circle on first paint
        if (firstPaint) {
            spawnCircle();
            firstPaint = false;
        }

        // draw circle
        g.setColor(Color.RED);
        g.fillOval(circleX, circleY, CIRCLE_SIZE, CIRCLE_SIZE);

        // draw box
        g.setColor(Color.BLUE);
        g.fillRect(x, y, SIZE, SIZE);

        // draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Score: " + score, 10, 20);
    }

    // key listener
    @Override
    public void keyPressed(KeyEvent e) {
        // handle arrow keys
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                y = Math.max(y - 10, 0);
                break;
            case KeyEvent.VK_DOWN:
                y = Math.min(y + 10, getHeight() - SIZE);
                break;
            case KeyEvent.VK_LEFT:
                x = Math.max(x - 10, 0);
                break;
            case KeyEvent.VK_RIGHT:
                x = Math.min(x + 10, getWidth() - SIZE);
                break;
        }
        checkCollision();
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
