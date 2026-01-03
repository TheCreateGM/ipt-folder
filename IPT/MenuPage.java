import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MenuPage extends JFrame implements ActionListener {

    JButton catchTheCircleButton;
    JButton keyListenerGamesButton;
    JButton exitButton;

    public MenuPage() {
        JPanel panel = new JPanel();

        catchTheCircleButton = new JButton("Catch The Circle");
        keyListenerGamesButton = new JButton("KeyListener Games");
        exitButton = new JButton("Exit");

        catchTheCircleButton.addActionListener(this);
        keyListenerGamesButton.addActionListener(this);
        exitButton.addActionListener(this);

        panel.add(catchTheCircleButton);
        panel.add(keyListenerGamesButton);
        panel.add(exitButton);

        add(panel);

        setTitle("Menu Page");
        pack();
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new MenuPage();
    }
}
