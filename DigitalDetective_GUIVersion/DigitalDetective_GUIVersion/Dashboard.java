
import javax.swing.*;
import java.awt.*;

public class Dashboard {

    public static void showScreen(String username) {

        JFrame frame = new JFrame("Digital Detective - Dashboard");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(36, 26, 23));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Heading
        JLabel heading = new JLabel("DETECTIVE DASHBOARD");
        heading.setFont(new Font("Georgia", Font.BOLD, 30));
        heading.setForeground(new Color(245, 235, 221));
        heading.setHorizontalAlignment(JLabel.CENTER);

        JLabel welcome = new JLabel("Welcome, " + username);
        welcome.setFont(new Font("Georgia", Font.PLAIN, 19));
        welcome.setForeground(new Color(217, 200, 181));
        welcome.setHorizontalAlignment(JLabel.CENTER);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBackground(new Color(36, 26, 23));
        topPanel.add(heading);
        topPanel.add(welcome);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Statistics Panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        statsPanel.setBackground(new Color(36, 26, 23));

        statsPanel.add(createCard("TOTAL CASES", "3"));
        statsPanel.add(createCard("CASES SOLVED", "0"));
        statsPanel.add(createCard("TOTAL SCORE", "0"));

        mainPanel.add(statsPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(
            new GridLayout(3, 1, 15, 15)
        );
        buttonPanel.setBackground(new Color(36, 26, 23));
        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 180, 10, 180)
        );

        JButton startButton = new JButton("START INVESTIGATION");
        JButton profileButton = new JButton("MY PROFILE");
        JButton logoutButton = new JButton("LOGOUT");

        styleButton(startButton);
        styleButton(profileButton);
        styleButton(logoutButton);

        buttonPanel.add(startButton);
        buttonPanel.add(profileButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions
        startButton.addActionListener(e -> {
            frame.dispose();
            GameScreen.showScreen(username);
        });

        profileButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                frame,
                "Detective Username: " + username,
                "My Profile",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        logoutButton.addActionListener(e -> {
            frame.dispose();
            Login.showScreen();
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    // Creates Dashboard Cards
    private static JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(new Color(73, 53, 43));
        card.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 16));
        titleLabel.setForeground(new Color(245, 235, 221));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Georgia", Font.BOLD, 30));
        valueLabel.setForeground(new Color(245, 235, 221));
        valueLabel.setHorizontalAlignment(JLabel.CENTER);

        card.add(titleLabel);
        card.add(valueLabel);

        return card;
    }

    // Styles Dashboard Buttons
    private static void styleButton(JButton button) {

        button.setFont(new Font("Georgia", Font.BOLD, 16));
        button.setBackground(new Color(73, 53, 43));
        button.setForeground(new Color(245, 235, 221));
        button.setFocusPainted(false);
    }
}
