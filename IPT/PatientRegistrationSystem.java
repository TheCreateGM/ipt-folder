import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PatientRegistrationSystem
    extends JFrame
    implements ActionListener {

    // AWT Components
    Panel formPanel;
    Label lblTitle, lblFirstName, lblLastName, lblAge, lblGender, lblBloodGroup, lblAddress, lblContact, lblSymptoms;
    TextField tfFirstName, tfLastName, tfAge, tfContact;
    TextArea taAddress;
    Button btnSubmit;
    Checkbox chkMale, chkFemale;
    CheckboxGroup genderGroup;
    Choice choiceBloodGroup;
    List listSymptoms;

    // Swing Component
    JToggleButton toggleVIP;

    // Menu Components
    JMenuBar menuBar;
    JMenu menuFile, menuHelp;
    JMenuItem miNew, miSave, miExit, miAbout;

    public PatientRegistrationSystem() {
        // Set up the Frame
        setTitle("Clinic Hijra Patient Registration");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Construct Menu Bar
        menuBar = new JMenuBar();
        menuFile = new JMenu("File");
        miNew = new JMenuItem("New");
        miSave = new JMenuItem("Save");
        miExit = new JMenuItem("Exit");
        menuFile.add(miNew);
        menuFile.add(miSave);
        menuFile.addSeparator();
        menuFile.add(miExit);

        menuHelp = new JMenu("Help");
        miAbout = new JMenuItem("About");
        menuHelp.add(miAbout);

        menuBar.add(menuFile);
        menuBar.add(menuHelp);
        setJMenuBar(menuBar);

        // Create Form Panel using AWT Panel and GridLayout
        formPanel = new Panel();
        formPanel.setLayout(new GridLayout(10, 2, 5, 5));

        // Title Label added at the top outside the grid
        lblTitle = new Label("Patient Registration Form");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle, BorderLayout.NORTH);

        // First Name
        lblFirstName = new Label("First Name:");
        tfFirstName = new TextField(20);
        formPanel.add(lblFirstName);
        formPanel.add(tfFirstName);

        // Last Name
        lblLastName = new Label("Last Name:");
        tfLastName = new TextField(20);
        formPanel.add(lblLastName);
        formPanel.add(tfLastName);

        // Age
        lblAge = new Label("Age:");
        tfAge = new TextField(5);
        formPanel.add(lblAge);
        formPanel.add(tfAge);

        // Gender with CheckboxGroup
        lblGender = new Label("Gender:");
        Panel genderPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        genderGroup = new CheckboxGroup();
        chkMale = new Checkbox("Male", genderGroup, true);
        chkFemale = new Checkbox("Female", genderGroup, false);
        genderPanel.add(chkMale);
        genderPanel.add(chkFemale);
        formPanel.add(lblGender);
        formPanel.add(genderPanel);

        // Blood Group using Choice
        lblBloodGroup = new Label("Blood Group:");
        choiceBloodGroup = new Choice();
        choiceBloodGroup.add("A+");
        choiceBloodGroup.add("A-");
        choiceBloodGroup.add("B+");
        choiceBloodGroup.add("B-");
        choiceBloodGroup.add("O+");
        choiceBloodGroup.add("O-");
        choiceBloodGroup.add("AB+");
        choiceBloodGroup.add("AB-");
        formPanel.add(lblBloodGroup);
        formPanel.add(choiceBloodGroup);

        // Address using TextArea
        lblAddress = new Label("Address:");
        taAddress = new TextArea("", 3, 20, TextArea.SCROLLBARS_VERTICAL_ONLY);
        formPanel.add(lblAddress);
        formPanel.add(taAddress);

        // Contact Number
        lblContact = new Label("Contact Number:");
        tfContact = new TextField(15);
        formPanel.add(lblContact);
        formPanel.add(tfContact);

        // Symptoms using List
        lblSymptoms = new Label("Symptoms:");
        listSymptoms = new List(4, false);
        listSymptoms.add("Fever");
        listSymptoms.add("Cough");
        listSymptoms.add("Headache");
        listSymptoms.add("Fatigue");
        formPanel.add(lblSymptoms);
        formPanel.add(listSymptoms);

        // Submit Button using AWT Button
        btnSubmit = new Button("Submit");
        btnSubmit.addActionListener(this);
        formPanel.add(new Label("")); // Spacer in grid layout
        formPanel.add(btnSubmit);

        // Add Swing Toggle Button for VIP Patient in its own panel at the bottom
        toggleVIP = new JToggleButton("VIP Patient");
        toggleVIP.addActionListener(this);
        Panel vipPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        vipPanel.add(toggleVIP);

        add(formPanel, BorderLayout.CENTER);
        add(vipPanel, BorderLayout.SOUTH);

        // Menu Items Action Listeners
        miExit.addActionListener(e -> System.exit(0));
        miNew.addActionListener(e -> clearForm());
        miSave.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Patient data saved!",
                "Save",
                JOptionPane.INFORMATION_MESSAGE
            )
        );
        miAbout.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Clinic Hijra Patient Registration System\nVersion 1.0",
                "About",
                JOptionPane.INFORMATION_MESSAGE
            )
        );
    }

    public void clearForm() {
        tfFirstName.setText("");
        tfLastName.setText("");
        tfAge.setText("");
        tfContact.setText("");
        taAddress.setText("");
        choiceBloodGroup.select(0);
        listSymptoms.removeAll();
        listSymptoms.add("Fever");
        listSymptoms.add("Cough");
        listSymptoms.add("Headache");
        listSymptoms.add("Fatigue");
        chkMale.setState(true);
        toggleVIP.setSelected(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit || e.getSource() == toggleVIP) {
            String firstName = tfFirstName.getText();
            String lastName = tfLastName.getText();
            String age = tfAge.getText();
            String contact = tfContact.getText();
            String bloodGroup = choiceBloodGroup.getSelectedItem();
            String gender = genderGroup.getSelectedCheckbox().getLabel();
            String address = taAddress.getText();
            String symptom = listSymptoms.getSelectedItem();
            boolean isVIP = toggleVIP.isSelected();

            String message =
                "Patient Details:\n" +
                "Name: " +
                firstName +
                " " +
                lastName +
                "\n" +
                "Age: " +
                age +
                "\n" +
                "Gender: " +
                gender +
                "\n" +
                "Blood Group: " +
                bloodGroup +
                "\n" +
                "Address: " +
                address +
                "\n" +
                "Contact: " +
                contact +
                "\n" +
                "Symptom: " +
                symptom +
                "\n" +
                "VIP: " +
                (isVIP ? "Yes" : "No");

            JOptionPane.showMessageDialog(
                this,
                message,
                "Patient Information",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        PatientRegistrationSystem prs = new PatientRegistrationSystem();
        prs.setVisible(true);
    }
}
