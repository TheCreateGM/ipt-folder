import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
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
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class main extends JFrame {
    // database donfig
    private static final String DBHOST = "localhost";
    private static final String DBPORT = "3306";
    private static final String DBNAME = "perkaya";
    private static final String USER = "root";
    private static final String PASS = "";

    // JDBC
    private static final String JDBC = "com.mysql.jdbc.Driver";
    private static final String JDBCURL = "jdbc:mysql://";

    // GUI
    private JTextField tfName;
    private JRadioButton rMale, rFemale;
    private ButtonGroup bgGender;
    private JTextField tfAge;
    private JComboBox cbGuard;
    private JCheckBox cbIll1, cbIll2, cbIll3;
    private JTextArea taNote;
    private JTextField tfAddr;
    private JButton btnAdd, btnClear, btnRef, btnExit;
    private JTable table;
    private DefaultTableModel tabModel;

    // constructor
    public main() {
        super("PERKAYA application");
        initComp();
        ensureData();
        loadTable();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // build GUI
    private void initComp() {
        Container c = getContentPane();
        c.setLayout(new BorderLayout(8, 8));

        // main frame
        JPanel pForm = new JPanel(new GridBagLayout());
        pForm.setBorder(new TitledBorder("Input Anak Yatim"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        // row 0 - name
        g.gridx = 0; g.gridy = 0;
        pForm.add(new JLabel("Name:"), g);
        tfName = new JTextField(20);
        g.gridx = 1; g.gridwidth = 3;
        pForm.add(tfName, g);
        g.gridwidth = 1;

        // row 1 - gender
        g.gridx = 0; g.gridy = 1;
        pForm.add(new JLabel("Gender:"), g);
        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        bgGender = new ButtonGroup();
        bgGender.add(rMale);
        bgGender.add(rFemale);
        JPanel pGender = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pGender.add(rMale);
        pGender.add(rFemale);
        g.gridx = 1; g.gridwidth = 3;
        pForm.add(pGender, g);
        g.gridwidth = 1;

        // row 2 - age + guardian
        // age
        g.gridx = 0; g.gridy = 2;
        pForm.add(new JLabel("Age:"), g);
        tfAge = new JTextField(4);
        g.gridx = 1;
        pForm.add(tfAge, g);

        // guardian
        g.gridx = 2;
        pForm.add(new JLabel("Guardian Status:"), g);
        cbGuard = new JComboBox(new String[] {
            "Orphan", "With Guardian", "Fostered", "Orther"
        });
        g.gridx = 3;
        pForm.add(cbGuard, g);

        // row 3 - illness
        g.gridx = 0; g.gridy = 3;
        pForm.add(new JLabel("Illnesses:"), g);
        cbIll1 = new JCheckBox("None");
        cbIll2 = new JCheckBox("Chronic");
        cbIll3 = new JCheckBox("Special Needs");
        JPanel pIll = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        pIll.add(cbIll1);
        pIll.add(cbIll2);
        pIll.add(cbIll3);
        g.gridx = 1; g.gridwidth = 3;
        pForm.add(pIll, g);
        g.gridwidth = 1;

        // row 4 - address
        g.gridx = 0; g.gridy = 4;
        pForm.add(new JLabel("Address:"), g);
        tfAddr = new JTextField(30);
        g.gridx = 1; g.gridwidth = 3;
        pForm.add(tfAddr, g);
        g.gridwidth = 1;

        // row 5 - notes
        g.gridx = 0; g.gridy = 5;
        g.anchor = GridBagConstraints.NORTHWEST;
        pForm.add(new JLabel("Notes:"), g);
        taNote = new JTextArea(4, 30);
        taNote.setLineWrap(true);
        taNote.setWrapStyleWord(true);
        JScrollPane spNote = new JScrollPane(taNote);
        g.gridx = 1; g.gridwidth = 3;
        pForm.add(spNote, g);
        g.anchor = GridBagConstraints.WEST;

        // row 6 - buttons
        JPanel pButton = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnAdd = new JButton("Add");
        btnClear = new JButton("Clear");
        btnRef = new JButton("Refresh");
        btnExit = new JButton("Exit");
        pButton.add(btnAdd);
        pButton.add(btnClear);
        pButton.add(btnRef);
        pButton.add(btnExit);
        g.gridx = 0; g.gridy = 6; g.gridwidth = 4;
        pForm.add(pButton, g);
        g.gridwidth = 1;

        // table
        String[] col = {"ID", "Name", "Gender", "Age", "Guardian", "Illnesses", "Address", "Notes", "Created"};
        tabModel = new DefaultTableModel(col, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(tabModel);
        JScrollPane spTable = new JScrollPane(table);
        spTable.setBorder(new TitledBorder("Data Anak Yatim"));

        // layout
        JSplitPane sp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, pForm, spTable);
        c.add(sp, BorderLayout.CENTER);

        // event handles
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

    // add button action
    private void onAdd() {
        String name = tfName.getText().trim();
        String gender = rMale.isSelected() ? "Male" : (rFemale.isSelected() ? "Female" : "");
        String ageTxt = tfAge.getText().trim();
        String guard = (String) cbGuard.getSelectedItem();
        String addr = tfAddr.getText().trim();
        String note = taNote.getText().trim();

        // validation
        if (name.length() < 1) {
            JOptionPane.showMessageDialog(this, "Name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int age = 0;
        if (ageTxt.length() > 0) {
            try {
                age = Integer.parseInt(ageTxt);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // ill combine
        StringBuilder ill = new StringBuilder();
        if (cbIll1.isSelected()) ill.append("None;");
        if (cbIll2.isSelected()) ill.append("Chronic;");
        if (cbIll3.isSelected()) ill.append("Special Need;");
        String illStr = ill.toString();

        // insert data
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            Class.forName(JDBC);
            conn = DriverManager.getConnection(getJDBC(), USER, PASS);
            String sql = "INSERT INTO yatim (name, gender, age, guardian, ill, address, note) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, gender);
            if (age > 0) ps.setInt(3, age);
            else ps.setNull(3, Types.INTEGER);
            ps.setString(4, guard);
            ps.setString(5, illStr);
            ps.setString(6, addr);
            ps.setString(7, note);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Record have been Insert.", "Success", JOptionPane.INFORMATION_MESSAGE);
                cForm();
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Insert fail.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            ps.close();
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    // clear button action
    private void cForm() {
        tfName.setText("");
        bgGender.clearSelection();
        tfAge.setText("");
        cbGuard.setSelectedIndex(0);
        cbIll1.setSelected(false);
        cbIll2.setSelected(false);
        cbIll3.setSelected(false);
        tfAddr.setText("");
        taNote.setText("");
    }

    // ensure databse and table
    private void ensureData() {
        Connection conn = null;
        Statement st = null;
        try {
            Class.forName(JDBC);
            String urlDb = JDBCURL + DBHOST + ":" + DBPORT + "/";
            conn = DriverManager.getConnection(urlDb, USER, PASS);
            st = conn.createStatement();
            st.executeUpdate("CREATE DATABASE IF NOT EXITS " + DBNAME + "CHARACTER SET utf8 COLLATE utf8_general_ci");
            st.close();
            conn.close();

            // connect
            conn = DriverManager.getConnection((getJDBC()), USER, PASS);
            st = conn.createStatement();
            String cTable = "CREATE TABLE IF NOT EXISTS yatim (id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, name VARCHAR(10), age INT, guardian VARCHAR(50), ill VARCHAR(255), address VARCHAR(255), note TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB DEFAULT CHARSET=utf8";
            st.executeUpdate(cTable);

            st.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB Setup Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // load table data
    private void loadTable() {
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            Class.forName(JDBC);
            conn = DriverManager.getConnection(getJDBC(), USER, PASS);
            st = conn.createStatement();
            rs = st.executeQuery("SELECT id, name, gender, age, guardian, ill, address, note, created_at FROM yatim ORDER BY id DESC");

            // clear model
            tabModel.setRowCount(0);
            while (rs.next()) {
                Vector row = new Vector();
                row.add(rs.getInt("id"));
                row.add(rs.getString("name"));
                row.add(rs.getString("gender"));
                int age = rs.getInt("age");
                if (rs.wasNull()) row.add("");
                else row.add(age);
                row.add(rs.getString("guardian"));
                row.add(rs.getString("ill"));
                row.add(rs.getString("address"));
                String n = rs.getString("note");
                if (n != null && n.length() > 50) n = n.substring(0, 50) + "...";
                row.add(n);
                row.add(rs.getTimestamp("created_at"));
                tabModel.addRow(row);
            }

            rs.close();
            st.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // string jdbc
    private String getJDBC() {
        return JDBCURL + DBHOST + ":" + DBPORT + "/" + DBNAME + "?useUniCode=true&characterEncoding=UTF-8";
    }

    // main method
    public static void main(String[] args) {
        // minimal GUI
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new main();
            }
        });
    }
}