package exersice;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;

public class MenuPage extends JFrame implements ActionListener {

    JButton catchTheCircleButton;
    JButton keyListenerGamesButton;
    JButton exitButton;

    public MenuPage() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        
        JLabel welcomeLabel = new JLabel("Welcome to the Menu Page!", JLabel.CENTER);
        catchTheCircleButton = new JButton("Catch The Circle");
        keyListenerGamesButton = new JButton("KeyListener Games");
        exitButton = new JButton("Exit");

        catchTheCircleButton.addActionListener(this);
        keyListenerGamesButton.addActionListener(this);
        exitButton.addActionListener(this);

        panel.add(welcomeLabel);
        panel.add(catchTheCircleButton);
        panel.add(keyListenerGamesButton);
        panel.add(exitButton);

        add(panel);

        setTitle("Menu Page - Haqote-Pad");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == catchTheCircleButton) {
            System.out.println("Launching Catch The Circle game...");
            // Launch MouseListenerDemo2
            SwingUtilities.invokeLater(() -> {
                MouseListenerDemo2 circleGame = new MouseListenerDemo2();
                circleGame.setVisible(true);
            });
        } else if (ae.getSource() == keyListenerGamesButton) {
            System.out.println("Launching KeyListener Games...");
            // Launch KeyListenerGame2
            SwingUtilities.invokeLater(() -> {
                javax.swing.JFrame keyFrame = new javax.swing.JFrame("KeyListener Game - Move the Box");
                KeyListenerGame2 keyGame = new KeyListenerGame2();
                keyFrame.addKeyListener(keyGame);
                keyFrame.add(keyGame);
                keyFrame.setSize(400, 400);
                keyFrame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                keyFrame.setVisible(true);
                keyFrame.setFocusable(true);
                keyFrame.requestFocusInWindow();
            });
        } else if (ae.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new MenuPage();
    }
}
