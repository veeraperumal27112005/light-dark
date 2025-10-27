import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ThemeDemo extends JFrame {
    private boolean isDarkTheme = false;
    private JPanel mainPanel;
    private JButton toggleButton;
    private JLabel titleLabel;
    private JTextArea textArea;

    // Define theme colors
    private static final Color LIGHT_BACKGROUND = new Color(240, 240, 240);
    private static final Color LIGHT_FOREGROUND = new Color(30, 30, 30);
    private static final Color DARK_BACKGROUND = new Color(50, 50, 50);
    private static final Color DARK_FOREGROUND = new Color(240, 240, 240);

    public ThemeDemo() {
        setTitle("Theme Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        // Initialize components
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        titleLabel = new JLabel("Theme Demo Application", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        textArea = new JTextArea("This is a sample text area.\nYou can write text here.\nThe theme will affect this area too.");
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);

        toggleButton = new JButton("Toggle Theme");
        toggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isDarkTheme = !isDarkTheme;
                applyTheme();
            }
        });

        // Add components to panel
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(toggleButton, BorderLayout.SOUTH);

        add(mainPanel);

        // Apply initial theme
        applyTheme();
    }

    private void applyTheme() {
        Color background = isDarkTheme ? DARK_BACKGROUND : LIGHT_BACKGROUND;
        Color foreground = isDarkTheme ? DARK_FOREGROUND : LIGHT_FOREGROUND;

        // Apply colors to components
        mainPanel.setBackground(background);
        titleLabel.setBackground(background);
        titleLabel.setForeground(foreground);
        textArea.setBackground(background);
        textArea.setForeground(foreground);
        textArea.setCaretColor(foreground);
        toggleButton.setBackground(isDarkTheme ? DARK_FOREGROUND : LIGHT_BACKGROUND);
        toggleButton.setForeground(isDarkTheme ? DARK_BACKGROUND : LIGHT_FOREGROUND);

        // Update the button text
        toggleButton.setText(isDarkTheme ? "Switch to Light Theme" : "Switch to Dark Theme");
    }

    public static void main(String[] args) {
        // Run the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ThemeDemo().setVisible(true);
            }
        });
    }
}