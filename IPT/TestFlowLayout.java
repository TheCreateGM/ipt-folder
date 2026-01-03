import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class TestFlowLayout extends JFrame {

    public TestFlowLayout() {
        super("Create Flow Layout");
        Container c = getContentPane();
        c.setLayout(new GridLayout(4, 5, 10, 10));
        Color[] colors = {
            Color.RED,
            Color.GREEN,
            Color.BLUE,
            Color.YELLOW,
            Color.PINK,
            Color.ORANGE,
        };
        Random rand = new Random();
        for (int i = 1; i <= 20; i++) {
            Button btn = new Button("Seat " + i);
            btn.setBackground(colors[rand.nextInt(colors.length)]);
            c.add(btn);
        }
        setSize(400, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        TestFlowLayout s = new TestFlowLayout();
        s.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
