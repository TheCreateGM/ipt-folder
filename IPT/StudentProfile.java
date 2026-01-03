import java.awt.*;
import java.awt.event.*;

/**
 * A Java AWT application that displays a student profile window.
 */
public class StudentProfile extends Frame {

    private static final String TITLE = "Student Profile UI";
    private static final String STUDENT_NAME = "Iqbal Afif";
    private static final String STUDENT_ID = "13DDT23F1036";
    private static final String STUDENT_COURSE = "Information Technology";
    private static final String CLOSE_BUTTON_TEXT = "Close";

    private Button closeButton;

    /**
     * Constructor to set up GUI components.
     */
    public StudentProfile() {
        super(TITLE);
        setupWindow();
        addComponents();
        addListeners();
    }

    private void setupWindow() {
        setLayout(new BorderLayout(10, 20));
        setBackground(new Color(240, 240, 240));
    }

    private void addComponents() {
        add(createTitlePanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private Panel createTitlePanel() {
        Panel titlePanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        Label titleLabel = new Label("STUDENT PROFILE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel);
        return titlePanel;
    }

    private Panel createCenterPanel() {
        Panel infoPanel = new Panel(new GridLayout(3, 2, 10, 15));
        addStudentInfo(infoPanel);

        Panel centerContainer = new Panel(
            new FlowLayout(FlowLayout.CENTER, 20, 0)
        );
        centerContainer.add(infoPanel);
        return centerContainer;
    }

    private void addStudentInfo(Panel panel) {
        panel.add(new Label("Name :", Label.RIGHT));
        panel.add(createTextField(STUDENT_NAME));

        panel.add(new Label("Student ID :", Label.RIGHT));
        panel.add(createTextField(STUDENT_ID));

        panel.add(new Label("Course :", Label.RIGHT));
        panel.add(createTextField(STUDENT_COURSE));
    }

    private TextField createTextField(String text) {
        TextField textField = new TextField(text, 20);
        textField.setEditable(false);
        return textField;
    }

    private Panel createButtonPanel() {
        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        closeButton = new Button(CLOSE_BUTTON_TEXT);
        closeButton.setPreferredSize(new Dimension(80, 30));
        buttonPanel.add(closeButton);
        return buttonPanel;
    }

    private void addListeners() {
        closeButton.addActionListener(e -> System.exit(0));

        addWindowListener(
            new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            }
        );
    }

    /**
     * Main method to run the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new StudentProfile());
    }
}
