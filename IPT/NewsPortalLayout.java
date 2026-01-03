import java.awt.*;
import javax.swing.*;

public class NewsPortalLayout extends JFrame {

    public NewsPortalLayout() {
        // 1. Set up the main frame
        super("BorderLayout Example - News Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Set main layout with 10px gaps

        // 2. Create the NORTH component (Header)
        JLabel headerLabel = new JLabel(
            "?? My News Portal",
            SwingConstants.CENTER
        );
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // 3. Create the SOUTH component (Footer)
        JLabel footerLabel = new JLabel(
            "© 2025 All rights reserved",
            SwingConstants.CENTER
        );

        // 4. Create the EAST component (Ads Panel)
        JPanel adsPanel = new JPanel();
        adsPanel.setLayout(new BorderLayout()); // Use BorderLayout to center the label
        adsPanel.setPreferredSize(new Dimension(100, 100)); // Give it a preferred width
        adsPanel.add(new JLabel("Ads Here"), BorderLayout.NORTH);

        // 5. Create the WEST component (Menu Panel with Buttons)
        JPanel menuPanel = new JPanel();
        // Use GridLayout for a vertical stack of buttons (4 rows, 1 column)
        menuPanel.setLayout(new GridLayout(4, 1, 5, 5)); // 5px vertical/horizontal gaps

        // Create and add buttons to the menu panel
        menuPanel.add(new JButton("Home"));
        menuPanel.add(new JButton("Politics"));
        menuPanel.add(new JButton("Sports"));
        menuPanel.add(new JButton("Tech"));

        // 6. Create the CENTER component (Main Article Area)
        JTextArea mainArticleArea = new JTextArea("Main article goes here...");
        mainArticleArea.setFont(new Font("Serif", Font.PLAIN, 14));
        mainArticleArea.setLineWrap(true); // Wrap text to the next line
        mainArticleArea.setWrapStyleWord(true); // Wrap at word boundaries
        mainArticleArea.setEditable(false);
        // Add padding inside the text area
        mainArticleArea.setMargin(new Insets(10, 10, 10, 10));

        // Put the text area in a scroll pane in case the article is long
        JScrollPane articleScrollPane = new JScrollPane(mainArticleArea);

        // 7. Add all components to the main frame's BorderLayout
        add(headerLabel, BorderLayout.NORTH);
        add(footerLabel, BorderLayout.SOUTH);
        add(adsPanel, BorderLayout.EAST);
        add(menuPanel, BorderLayout.WEST);
        add(articleScrollPane, BorderLayout.CENTER); // Add the scroll pane here

        // 8. Finalize and display the frame
        pack(); // Sizes the frame to fit the preferred sizes of its components
        setMinimumSize(new Dimension(400, 300)); // Prevent making the window too small
        setLocationRelativeTo(null); // Center the window on the screen
        setVisible(true);
    }

    public static void main(String[] args) {
        // It's best practice to create and show Swing GUIs on the Event Dispatch Thread
        SwingUtilities.invokeLater(
            new Runnable() {
                public void run() {
                    new NewsPortalLayout();
                }
            }
        );
    }
}
