import java.awt.*;

public class PanelExample extends Frame {

    public static void main(String[] args) {
        PanelExample app = new PanelExample();
        app.setTitle("Panel Example");
        app.setSize(400, 300);
        app.setLayout(new BorderLayout());

        Panel p = new Panel();
        p.setBackground(Color.GRAY);

        p.setLayout(null);

        Button b1 = new Button("Button 1");
        b1.setBounds(40, 20, 80, 30);
        b1.setBackground(Color.YELLOW);

        Button b2 = new Button("Button 2");
        b2.setBounds(130, 20, 80, 30);
        b2.setBackground(Color.GREEN);

        p.add(b1);
        p.add(b2);

        app.add(p, BorderLayout.CENTER);
        app.setVisible(true);
    }
}
