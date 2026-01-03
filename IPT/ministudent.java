import java.awt.*;
import javax.swing.*;

public class ministudent extends Frame {

    public ministudent() {
        setTitle("Mini student dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);

        // Use BorderLayout for the main layout
        setLayout(new BorderLayout());

        // North - title bar (flow layout)
        Panel northPanel = new Panel(new FlowLayout());
        northPanel.add(new Label("Welcome to SMASZA Library Portal"));
        add(northPanel, BorderLayout.NORTH);

        // Left side - navigation menu (vertical buttons using BoxLayout), next to main content area
        Panel navPanel = new Panel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.add(new Button("Search Books"));
        navPanel.add(Box.createVerticalStrut(5));
        navPanel.add(new Button("Borrow"));
        navPanel.add(Box.createVerticalStrut(5));
        navPanel.add(new Button("Return"));
        add(navPanel, BorderLayout.WEST);

        // Center - main content area (grid layout)
        Panel rightPanel = new Panel();
        rightPanel.setLayout(new GridLayout(2, 2, 5, 5));
        rightPanel.add(new Button("Book List"));
        rightPanel.add(new Button("Borrowed Books"));
        rightPanel.add(new Button("Due Date"));
        rightPanel.add(new Button("New Arrivals"));
        add(rightPanel, BorderLayout.CENTER);

        // South - footer (flow layout)
        Panel southPanel = new Panel(new FlowLayout());
        southPanel.add(new Label("Copyright © 2025 SMASZA Library"));
        add(southPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ministudent frame = new ministudent();
            frame.setVisible(true);
        });
    }
}
