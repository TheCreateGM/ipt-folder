import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PatientRegistrationApp {

    // Patient data (for demonstration purposes)
    static ArrayList<String> patientIds = new ArrayList<>();
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<String> dobs = new ArrayList<>();
    static ArrayList<String> contactNumbers = new ArrayList<>();
    static ArrayList<String> medicalHistories = new ArrayList<>();

    public static void main(String[] args) {
        Frame mainFrame = new Frame("Clinic Hijra Patient Registration System");
        mainFrame.setSize(800, 600);
        mainFrame.setLayout(new BorderLayout());

        // Create Menu Bar
        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu patientMenu = new Menu("Patient");

        fileMenu.add(new MenuItem("New"));
        fileMenu.add(new MenuItem("Open"));
        fileMenu.add(new MenuItem("Save"));
        fileMenu.add(new MenuItem("Exit"));

        editMenu.add(new MenuItem("Edit"));
        editMenu.add(new MenuItem("Delete"));

        patientMenu.add(new MenuItem("Register"));
        patientMenu.add(new MenuItem("Search"));
        patientMenu.add(new MenuItem("Display List"));
        patientMenu.add(new MenuItem("Help"));

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(patientMenu);

        mainFrame.setMenuBar(menuBar);

        // Patient Details Panel
        Panel patientDetailsPanel = new Panel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;

        int row = 0;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.CENTER;
        Label detailsTitle = new Label("Patient Details:");
        detailsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        patientDetailsPanel.add(detailsTitle, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;

        row++;
        gbc.gridy = row;
        gbc.gridx = 0;
        patientDetailsPanel.add(new Label("Patient ID:"), gbc);
        gbc.gridx = 1;
        TextField idField = new TextField("", 20);
        patientDetailsPanel.add(idField, gbc);

        row++;
        gbc.gridy = row;
        gbc.gridx = 0;
        patientDetailsPanel.add(new Label("Name:"), gbc);
        gbc.gridx = 1;
        TextField nameField = new TextField("", 30);
        patientDetailsPanel.add(nameField, gbc);

        row++;
        gbc.gridy = row;
        gbc.gridx = 0;
        patientDetailsPanel.add(new Label("Date of Birth:"), gbc);
        gbc.gridx = 1;
        TextField dobField = new TextField("", 20);
        patientDetailsPanel.add(dobField, gbc);

        row++;
        gbc.gridy = row;
        gbc.gridx = 0;
        patientDetailsPanel.add(new Label("Contact Number:"), gbc);
        gbc.gridx = 1;
        TextField contactField = new TextField("", 20);
        patientDetailsPanel.add(contactField, gbc);

        row++;
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        patientDetailsPanel.add(new Label("Medical History:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        TextArea medHistArea = new TextArea(
            "",
            4,
            30,
            TextArea.SCROLLBARS_VERTICAL_ONLY
        );
        patientDetailsPanel.add(medHistArea, gbc);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.WEST;

        // Registration Panel
        Panel patientRegistrationPanel = new Panel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 10, 5, 10);
        gbc2.anchor = GridBagConstraints.WEST;
        gbc2.fill = GridBagConstraints.NONE;

        int regRow = 0;
        gbc2.gridx = 0;
        gbc2.gridy = regRow;
        gbc2.gridwidth = 2;
        gbc2.weightx = 1.0;
        gbc2.weighty = 0.0;
        gbc2.anchor = GridBagConstraints.CENTER;
        Label regTitle = new Label("Registration Form:");
        regTitle.setFont(new Font("Arial", Font.BOLD, 16));
        patientRegistrationPanel.add(regTitle, gbc2);

        gbc2.anchor = GridBagConstraints.WEST;
        gbc2.gridwidth = 1;
        gbc2.weightx = 0.0;

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        patientRegistrationPanel.add(new Label("Patient ID:"), gbc2);
        gbc2.gridx = 1;
        TextField regIdField = new TextField(20);
        patientRegistrationPanel.add(regIdField, gbc2);

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        patientRegistrationPanel.add(new Label("Name:"), gbc2);
        gbc2.gridx = 1;
        TextField regNameField = new TextField(30);
        patientRegistrationPanel.add(regNameField, gbc2);

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        patientRegistrationPanel.add(new Label("Date of Birth:"), gbc2);
        gbc2.gridx = 1;
        TextField regDobField = new TextField(20);
        patientRegistrationPanel.add(regDobField, gbc2);

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        patientRegistrationPanel.add(new Label("Contact Number:"), gbc2);
        gbc2.gridx = 1;
        TextField regContactField = new TextField(20);
        patientRegistrationPanel.add(regContactField, gbc2);

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        gbc2.anchor = GridBagConstraints.NORTHWEST;
        patientRegistrationPanel.add(new Label("Medical History:"), gbc2);
        gbc2.gridx = 1;
        gbc2.fill = GridBagConstraints.BOTH;
        gbc2.weighty = 1.0;
        TextArea regMedHistArea = new TextArea(
            "",
            4,
            30,
            TextArea.SCROLLBARS_VERTICAL_ONLY
        );
        patientRegistrationPanel.add(regMedHistArea, gbc2);
        gbc2.fill = GridBagConstraints.NONE;
        gbc2.weighty = 0.0;
        gbc2.anchor = GridBagConstraints.WEST;

        regRow++;
        gbc2.gridy = regRow;
        gbc2.gridx = 0;
        gbc2.gridwidth = 1;
        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        Button registerBtn = new Button("Register");
        Button cancelBtn = new Button("Cancel");
        buttonPanel.add(registerBtn);
        buttonPanel.add(cancelBtn);
        gbc2.gridwidth = 2;
        patientRegistrationPanel.add(buttonPanel, gbc2);

        // Use a container panel with GridBagLayout to arrange the two panels vertically and center them
        Panel centerPanel = new Panel(new GridBagLayout());
        GridBagConstraints centerGbc = new GridBagConstraints();
        centerGbc.gridx = 0;
        centerGbc.gridy = 0;
        centerGbc.weightx = 1.0;
        centerGbc.weighty = 0.5;
        centerGbc.fill = GridBagConstraints.HORIZONTAL;
        centerGbc.anchor = GridBagConstraints.NORTH;
        centerPanel.add(patientDetailsPanel, centerGbc);

        centerGbc.gridy = 1;
        centerGbc.weighty = 0.5;
        centerGbc.insets = new Insets(30, 0, 0, 0);
        centerPanel.add(patientRegistrationPanel, centerGbc);

        mainFrame.add(centerPanel, BorderLayout.CENTER);

        // Register Button Action
        registerBtn.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String pid = regIdField.getText();
                    String pname = regNameField.getText();
                    String pdob = regDobField.getText();
                    String pcontact = regContactField.getText();
                    String pmedhist = regMedHistArea.getText();

                    patientIds.add(pid);
                    names.add(pname);
                    dobs.add(pdob);
                    contactNumbers.add(pcontact);
                    medicalHistories.add(pmedhist);

                    System.out.println(
                        "Registering Patient: " +
                        pid +
                        ", " +
                        pname +
                        ", " +
                        pdob +
                        ", " +
                        pcontact +
                        ", " +
                        pmedhist
                    );

                    regIdField.setText("");
                    regNameField.setText("");
                    regDobField.setText("");
                    regContactField.setText("");
                    regMedHistArea.setText("");
                }
            }
        );

        // Cancel Button Action
        cancelBtn.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    regIdField.setText("");
                    regNameField.setText("");
                    regDobField.setText("");
                    regContactField.setText("");
                    regMedHistArea.setText("");
                }
            }
        );

        // Window close
        mainFrame.addWindowListener(
            new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            }
        );

        mainFrame.setVisible(true);
    }
}
