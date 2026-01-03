import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class main extends JFrame {
    // database connection
    private static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    private static final String DB_URL_BASE = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "perkaya";
    private static final String DB_URL = DB_URL_BASE + DB_NAME;
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    // component
    private JTextField tfName;
    private JRadioButton rMale, rFemale;
    private ButtonGroup bgGender;
    private JTextField tfAge;
    private JComboBox cbGuard;
    private JCheckBox cIll1, cIll2, cIll3;
    private JTextArea taNote;
    private JTextField tfAddr;
    private JButton btnAdd, btnClear, btnRef, btnExit;
    private JTable table;
    private DefaultTableModel tabModel;

    // constructor
    public main() {
        super("PERKAYA");
        initComp();
        try {
            initDb();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database init error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        loadTable();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // build component
    private void initComp() {
        Container c = getContentPane();
        c.setLayout(new BorderLayout(8, 8));

        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(new TitledBorder("Input Anak Yatim"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0;
        p.add(new JLabel("name:"), g);
        tfName = new JTextField(20);
        g.gridx = 1; g.gridwidth = 3;
        p.add(tfName, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 1;
        p.add(new JLabel("Gender:"), g);
        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        bgGender = new ButtonGroup();
        bgGender.add(rMale);
        bgGender.add(rFemale);
        JPanel pGender = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pGender.add(rMale);
        pGender.add(rFemale);
        g.gridx = 1; g.gridwidth = 3;
        p.add(pGender, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 2;
        p.add(new JLabel("Age:"), g);
        tfAge = new JTextField(4);
        g.gridx = 1;
        p.add(tfAge, g);

        g.gridx = 2;
        p.add(new JLabel("Guardion Status:"), g);
        cbGuard = new JComboBox(new String[] {
            "Orphan", "With Guardian", "Fostered", "Other"
        });
        g.gridx = 3;
        p.add(cbGuard, g);

        g.gridx = 0; g.gridy = 3;
        p.add(new JLabel("Illnesses:"), g);
        cIll1 = new JCheckBox("None");
        cIll2 = new JCheckBox("Chronic");
        cIll3 = new JCheckBox("Special Needs");
        JPanel pIll = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pIll.add(cIll1);
        pIll.add(cIll2);
        pIll.add(cIll3);
        g.gridx = 1; g.gridwidth = 3;
        p.add(pIll, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 4;
        p.add(new JLabel("Address:"), g);
        tfAddr = new JTextField(30);
        g.gridx = 1; g.gridwidth = 3;
        p.add(tfAddr, g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 5;
        g.anchor = GridBagConstraints.NORTHWEST;
        p.add(new JLabel("Notes:"), g);
        taNote = new JTextArea(4, 30);
        taNote.setLineWrap(true);
        taNote.setWrapStyleWord(true);
        JScrollPane spNote = new JScrollPane(taNote);
        g.gridx = 1; g.gridwidth = 3;
        p.add(spNote, g);
        g.anchor = GridBagConstraints.WEST;

        JPanel pBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnAdd = new JButton("Add");
        btnClear = new JButton("Clear");
        btnRef = new JButton("Refresh");
        btnExit = new JButton("Exit");
        pBtn.add(btnAdd);
        pBtn.add(btnClear);
        pBtn.add(btnRef);
        pBtn.add(btnExit);
        g.gridx = 0; g.gridy= 6; g.gridwidth = 4;
        p.add(pBtn, g);
        g.gridwidth = 1;

        String[] cols = {
            "ID", "Name", "Gender", "Age", "Guardian", "Illnesses", "Address", "Notes", "Created"
        };
        tabModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row,int col) {
                return false;
            }
        };
        table = new JTable(tabModel);
        JScrollPane spTab = new JScrollPane(table);
        spTab.setBorder(new TitledBorder("Data Anak Yatim"));

        JSplitPane sp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, p, spTab);
        c.add(sp, BorderLayout.CENTER);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onAdd();
            }
        });
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cForm();
            }
        });
        btnRef.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadTable();
            }
        });
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void onAdd() {
        String name = tfName.getText().trim();
        String gender = rMale.isSelected() ? "Male" : (rFemale.isSelected() ? "Female" : "");
        String ageStr = tfAge.getText().trim();
        String guard = (String) cbGuard.getSelectedItem();
        String addr = tfAddr.getText().trim();
        String note = taNote.getText().trim();

        if (name.length() < 1) {
            JOptionPane.showMessageDialog(this, "Name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int age = 0;
        if (ageStr.length() > 0) {
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Age must be number.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        StringBuilder ill = new StringBuilder();
        if (cIll1.isSelected()) ill.append("None");
        if (cIll2.isSelected()) ill.append("Chronic");
        if (cIll3.isSelected()) ill.append("Special Need");
        String illStr = ill.toString();
        
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            String sql = "INSERT INTO yatim (name, gender, age, guardian, ill, address, note) VALUES(?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setInt(3, age);
            ps.setString(4, guard);
            ps.setString(5, illStr);
            ps.setString(6, addr);
            ps.setString(7, note);
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (ps != null) try {
                ps.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }
    }
    
    private void cForm() {
        tfName.setText("");
        bgGender.clearSelection();
        tfAge.setText("");
        cbGuard.setSelectedIndex(0);
        cIll1.setSelected(false);
        cIll2.setSelected(false);
        cIll3.setSelected(false);
        tfAddr.setText("");
        taNote.setText("");
    }

    // init data
    private void initDb() throws Exception {
        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            throw new Exception("JDBC Driver not found.");
        }

        Connection conn = null;
        Statement st = null;
        try {
            conn = DriverManager.getConnection(DB_URL_BASE, DB_USER, DB_PASS);
            st = conn.createStatement();
            st.executeUpdate("CREATE IF NOT EXISTS " + DB_NAME);
        } finally {
            if (st != null) try {
                st.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }

        Connection c2 = null;
        PreparedStatement ps = null;
        try {
            c2 = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            String cSql = "CREATE TABLE IF NOT EXISTS yatim (id INT NOT NULL AUTO_INCREMENT, name VARCHAR(10), age INT, guardian VARCHAR(50), ill VARCHAR(255), address VARCHAR(255), note TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, PRIMARY KEY(id))";
            ps = c2.prepareStatement(cSql);
            ps.executeUpdate();
        } finally {
            if (c2 != null) try {
                c2.close();
            } catch (Exception e) {}

            if (ps != null) try {
                ps.close();
            } catch (Exception e) {}
        }
    }

    // load table
    private void loadTable() {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            st = conn.createStatement();
            rs = st.executeQuery("SELECT id, name, gender, age, guardian, ill, address, note, created_at FROM yatim ORDER BY id DESC");

            tabModel.setRowCount(0);
            while (rs.next()) {
                Vector<Object> row = new Vector();
                row.add(rs.getInt("id"));
                row.add(rs.getString("name"));
                row.add(rs.getString("gender"));
                row.add(rs.getInt("age"));
                row.add(rs.getString("guardian"));
                row.add(rs.getString("ill"));
                row.add(rs.getString("address"));
                row.add(rs.getString("note"));
                row.add(rs.getTimestamp("created_at"));
                tabModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (rs != null) try {
                rs.close();
            } catch (Exception e) {}

            if (st != null) try {
                st.close();
            } catch (Exception e) {}

            if (conn != null) try {
                conn.close();
            } catch (Exception e) {}
        }
    }

    // main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                main f = new main();
                f.setVisible(true);
            }
        });
    }
}