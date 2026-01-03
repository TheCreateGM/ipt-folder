import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {
    JButton btnOrphan, btnStaff, btnDonate, btnVisit, btnExit;
    JLabel lblTitle, lblWelcome, lblInfo;
    JPanel mainPanel, btnPanel, lblPanel;

    public Main() {
        // Frame settings
        setTitle("Orphanage Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Database
        if (DatabaseConfig.testConnection()) {
            JOptionPane.showMessageDialog(this, "Database connected successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to connect to the database.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        initComponents();

        setVisible(true);
    }

    private void initComponents() {
        // Initialize components
        btnOrphan = new JButton("Orphan");
        btnStaff = new JButton("Staff");
        btnDonate = new JButton("Donate");
        btnVisit = new JButton("Visit");
        btnExit = new JButton("Exit");

        lblTitle = new JLabel("Welcome to the Orphanage Management System", JLabel.CENTER);
        lblWelcome = new JLabel("Please choose an option below:", JLabel.CENTER);
        lblInfo = new JLabel("Your support makes a difference!", JLabel.CENTER);

        // Set up panels
        mainPanel = new JPanel(new BorderLayout());
        btnPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        lblPanel = new JPanel(new GridLayout(3, 1));

        // Add buttons to button panel
        btnPanel.add(btnOrphan);
        btnPanel.add(btnStaff);
        btnPanel.add(btnDonate);
        btnPanel.add(btnVisit);
        btnPanel.add(btnExit);

        // Add labels to label panel
        lblPanel.add(lblTitle);
        lblPanel.add(lblWelcome);
        lblPanel.add(lblInfo);

        // Add panels to main panel
        mainPanel.add(lblPanel, BorderLayout.NORTH);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        // Add main panel to frame
        add(mainPanel);

        // Add action listeners
        btnOrphan.addActionListener(this);
        btnStaff.addActionListener(this);
        btnDonate.addActionListener(this);
        btnVisit.addActionListener(this);
        btnExit.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnOrphan) {
            new OrphanModule();
        } else if (e.getSource() == btnStaff) {
            new StaffModule();
        } else if (e.getSource() == btnDonate) {
            new DonateModule();
        } else if (e.getSource() == btnVisit) {
            new VisitModule();
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}