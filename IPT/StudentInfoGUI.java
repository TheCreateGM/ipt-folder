import javax.swing.*;

// class student info gui
public class StudentInfoGUI {

    // main method
    public static void main(String[] args) {
        // Frame
        JFrame f = new JFrame("Student Info");
        f.setSize(350, 290);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);

        // Label - Name
        JLabel nameL = new JLabel("Name Pelajar:");
        nameL.setBounds(20, 20, 100, 25);
        JTextField nameF = new JTextField();
        nameF.setBounds(130, 20, 150, 25);

        // Label - Number mactrix
        JLabel matrixL = new JLabel("Number Matrix:");
        matrixL.setBounds(20, 60, 100, 25);
        JTextField matrixF = new JTextField();
        matrixF.setBounds(130, 60, 150, 25);

        // Label - Gender
        JLabel genderL = new JLabel("Gender:");
        genderL.setBounds(20, 100, 100, 25);

        // Radio Buttons for Gender
        JRadioButton maleRB = new JRadioButton("Male");
        maleRB.setBounds(130, 100, 70, 25);
        JRadioButton femaleRB = new JRadioButton("Female");
        femaleRB.setBounds(200, 100, 80, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRB);
        genderGroup.add(femaleRB);

        // CheckBox for Active status
        JCheckBox activeCB = new JCheckBox("Active");
        activeCB.setBounds(130, 130, 100, 25);

        // ComboBox for Program
        JLabel programL = new JLabel("Program:");
        programL.setBounds(20, 160, 100, 25);
        String[] programs = { "CS", "IT", "SE" };
        JComboBox<String> programCB = new JComboBox<>(programs);
        programCB.setBounds(130, 160, 150, 25);

        // Button
        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(100, 200, 100, 30);

        // Add
        f.add(nameL);
        f.add(nameF);
        f.add(matrixL);
        f.add(matrixF);
        f.add(genderL);
        f.add(maleRB);
        f.add(femaleRB);
        f.add(activeCB);
        f.add(programL);
        f.add(programCB);
        f.add(submitBtn);

        // Output
        f.setVisible(true);
    }
}
