import javax.swing.*;
import java.awt.*;

public class BackgroundColorExercise extends JFrame {
    private final JPanel canvas;

    public BackgroundColorExercise() {
        super("Background Colour");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Top toolbar with buttons
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton redBtn = new JButton("RED");
        JButton greenBtn = new JButton("GREEN");

        // Slightly larger bold font like in the slide
        Font btnFont = redBtn.getFont().deriveFont(Font.BOLD, 16f);
        redBtn.setFont(btnFont);
        greenBtn.setFont(btnFont);

        toolbar.add(redBtn);
        toolbar.add(greenBtn);
        add(toolbar, BorderLayout.NORTH);

        // Center panel whose background we change
        canvas = new JPanel();
        canvas.setOpaque(true);
        canvas.setBackground(Color.WHITE);
        add(canvas, BorderLayout.CENTER);

        // Button actions
        redBtn.addActionListener(e -> canvas.setBackground(Color.RED));
        greenBtn.addActionListener(e -> canvas.setBackground(Color.GREEN));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new BackgroundColorExercise().setVisible(true);
        });
    }
}
