import MenuPage;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login_old extends JFrame implements ActionListener {

    JTextField d = new JTextField(20);
    JPasswordField d1 = new JPasswordField(20);
    JButton e, e1;

    public Login_old() {
        JPanel b = new JPanel();
        JLabel c = new JLabel("Username: ");
        JLabel c1 = new JLabel("Passowrd: ");
        e = new JButton("Login");
        e.addActionListener(this);
        e1 = new JButton("Reset");
        e1.addActionListener(this);
        add(b);
        b.add(c);
        b.add(d);
        b.add(c1);
        b.add(d1);
        b.add(e);
        b.add(e1);
        setTitle("Login Form");
        pack();
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == e) {
            String aa = d.getText();
            @SuppressWarnings("deprecation")
            String bb = d1.getText();
            if (aa.equals("admin") && bb.equals("1234")) {
                JOptionPane.showMessageDialog(null, "Success");
                new MenuPage();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid password");
            }
        } else if (ae.getSource() == e1) {
            d.setText("");
            d1.setText("");
        }
    }

    public static void main(String[] args) {
        new Login_old();
    }
}
