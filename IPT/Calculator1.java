import java.awt.*;
import java.awt.event.*;

public class Calculator1 implements ActionListener {

    // object
    Frame f = new Frame("Umur");
    Label l1 = new Label("Pengiraan Umur Tahun Lahir");
    Label l2 = new Label("Tahun Semasa");
    Label l3 = new Label("Umur");

    TextField t1 = new TextField();
    TextField t2 = new TextField();
    TextField t3 = new TextField();

    Button b1 = new Button("Tentu");

    public Calculator1() {
        // layout
        f.setLayout(new GridLayout(4, 2));
        l1.setBounds(10, 10, 200, 20);
        l2.setBounds(10, 40, 200, 20);
        l3.setBounds(10, 70, 200, 20);
        t1.setBounds(10, 100, 200, 20);
        t2.setBounds(10, 130, 200, 20);
        t3.setBounds(10, 160, 200, 20);
        b1.setBounds(10, 190, 200, 20);

        // add components
        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(t3);
        f.add(b1);
        f.add(new Label()); // empty label for spacing

        // add action listeners
        b1.addActionListener(this);

        // set size and visibility
        f.setSize(300, 200);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int birthYear = Integer.parseInt(t1.getText());
        int currentYear = Integer.parseInt(t2.getText());
        int age = 0;

        if (e.getSource() == b1) {
            age = currentYear - birthYear;
        }

        t3.setText(String.valueOf(age));
    }

    public static void main(String[] args) {
        new Calculator1();
    }
}
