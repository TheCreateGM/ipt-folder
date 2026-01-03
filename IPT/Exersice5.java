import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Exersice5 extends JFrame implements ActionListener {

    private JTextField xInput, yInput;
    private JLabel answer;

    public Exersice5() {
        super("Simple Calculator");
        setBackground(Color.GRAY);

        xInput = new JTextField("0", 10);
        yInput = new JTextField("0", 10);

        JPanel xPanel = new JPanel();
        xPanel.add(new JLabel("x = "));
        xPanel.add(xInput);

        JPanel yPanel = new JPanel();
        yPanel.add(new JLabel("y = "));
        yPanel.add(yInput);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4));

        JButton plus = new JButton("+");
        plus.addActionListener(this);
        buttonPanel.add(plus);

        JButton minus = new JButton("-");
        minus.addActionListener(this);
        buttonPanel.add(minus);

        JButton multiply = new JButton("*");
        multiply.addActionListener(this);
        buttonPanel.add(multiply);

        JButton divide = new JButton("/");
        divide.addActionListener(this);
        buttonPanel.add(divide);

        answer = new JLabel("x + y = 0", JLabel.CENTER);
        answer.setForeground(Color.RED);
        answer.setBackground(Color.WHITE);
        answer.setOpaque(true);

        setLayout(new GridLayout(4, 1, 3, 3));
        add(xPanel);
        add(yPanel);
        add(buttonPanel);
        add(answer);
    }

    public void actionPerformed(ActionEvent evt) {
        double x, y;
        try {
            String xStr = xInput.getText();
            x = Double.parseDouble(xStr);
        } catch (NumberFormatException e) {
            answer.setText("Illegal data for x.");
            xInput.requestFocus();
            return;
        }

        try {
            String yStr = yInput.getText();
            y = Double.parseDouble(yStr);
        } catch (NumberFormatException e) {
            answer.setText("Illegal data for y.");
            yInput.requestFocus();
            return;
        }

        String op = evt.getActionCommand();
        if (op.equals("+")) answer.setText("x + y = " + (x + y));
        else if (op.equals("-")) answer.setText("x - y = " + (x - y));
        else if (op.equals("*")) answer.setText("x * y = " + (x * y));
        else if (op.equals("/")) {
            if (y == 0) answer.setText("Can't divide by zero!");
            else answer.setText("x / y = " + (x / y));
        }
    }

    public static void main(String[] args) {
        Exersice5 calc = new Exersice5();
        calc.setLocation(100, 100);
        calc.setSize(300, 200);
        calc.setResizable(false);
        calc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calc.setVisible(true);
    }
}
