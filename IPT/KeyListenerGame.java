import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;

public class KeyListenerGame extends JPanel implements KeyListener {

    // position
    private int x = 50;
    private int y = 50;
    private final int SIZE = 50;

    public static void main(String[] args) {
        // frame
        JFrame f = new JFrame("KeyListener Game - Move the Box");
        KeyListenerGame game = new KeyListenerGame();
        // add key listerner
        f.addKeyListener(game);
        f.add(game);

        // set frame
        f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        // focus frame
        f.setFocusable(true);
        f.requestFocusInWindow();
    }

    // contructor panel
    public KeyListenerGame() {
        setBackground(Color.WHITE);
    }

    // draw box
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLUE);
        g.fillRect(x, y, SIZE, SIZE);
    }

    // implement key listener
    @Override
    public void keyPressed(KeyEvent e) {
        // handle arrow key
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
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
