
import javax.swing.*;
import java.awt.*;

public class GameScreen {

    private static int score = 0;

    public static void showScreen(String username) {

        CaseManager manager = new CaseManager();

        JFrame frame = new JFrame("Digital Detective - Investigation");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(73, 53, 43));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel topPanel = new JPanel(new BorderLayout());
       topPanel.setBackground(new Color(36, 26, 23));

        JLabel heading = new JLabel("DIGITAL DETECTIVE");
        heading.setForeground(new Color(245, 235, 221));
        heading.setFont(new Font("Georgia", Font.BOLD, 32));

        JLabel welcome = new JLabel("Welcome, " + username);
        welcome.setForeground(new Color(217, 200, 181));

        JButton backButton = new JButton("Back to Login");
        JButton dashboardButton = new JButton("Back to Dashboard");

        topPanel.add(heading, BorderLayout.WEST);
        topPanel.add(welcome, BorderLayout.CENTER);
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        rightPanel.setBackground(new Color(36, 26, 23));

        rightPanel.add(dashboardButton);
        rightPanel.add(backButton);

        topPanel.add(rightPanel, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.setBackground(new Color(73, 53, 43));

        JPanel casePanel = new JPanel();
        casePanel.setLayout(new BoxLayout(casePanel, BoxLayout.Y_AXIS));
        casePanel.setBackground(new Color(73, 53, 43));
        casePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JComboBox<MysteryCase> caseBox = new JComboBox<>(
            manager.getCases().toArray(new MysteryCase[0])
        );

        JLabel selectLabel = new JLabel("SELECT YOUR MYSTERY CASE");
        JLabel storyLabel = new JLabel("CASE STORY");
        JLabel evidenceTitle = new JLabel("CLUES AND EVIDENCE");

        // Font size and style
        selectLabel.setFont(new Font("Georgia", Font.BOLD, 22));
        storyLabel.setFont(new Font("Georgia", Font.BOLD, 22));
        evidenceTitle.setFont(new Font("Georgia", Font.BOLD, 22));

        // Text color
        selectLabel.setForeground(new Color(245, 235, 221));
        storyLabel.setForeground(new Color(245, 235, 221));
        evidenceTitle.setForeground(new Color(245, 235, 221));

        // Alignment
        selectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        storyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        evidenceTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea storyArea = new JTextArea(4, 50);
        storyArea.setLineWrap(true);
        storyArea.setWrapStyleWord(true);
        storyArea.setEditable(false);

        casePanel.add(selectLabel);
        casePanel.add(caseBox);
        casePanel.add(Box.createVerticalStrut(10));
        casePanel.add(storyLabel);
        casePanel.add(new JScrollPane(storyArea));

        JPanel investigationPanel = new JPanel();
        investigationPanel.setLayout(new BoxLayout(
            investigationPanel, BoxLayout.Y_AXIS
        ));
        investigationPanel.setBackground(new Color(73, 53, 43));;
        investigationPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));


        JTextArea evidenceArea = new JTextArea(4, 50);
        evidenceArea.setEditable(false);
        evidenceArea.setLineWrap(true);

        JButton investigateButton = new JButton("Investigate Clues");
        JButton statementButton = new JButton("View Suspect Statements");

        investigationPanel.add(evidenceTitle);
        investigationPanel.add(new JScrollPane(evidenceArea));
        JPanel buttonPanel = new JPanel(
        new FlowLayout(FlowLayout.CENTER, 12, 5)
        );

        buttonPanel.setBackground(new Color(73, 53, 43));

        buttonPanel.add(investigateButton);
        buttonPanel.add(statementButton);

        investigationPanel.add(buttonPanel);

        centerPanel.add(casePanel);
        centerPanel.add(investigationPanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        investigationPanel.setBackground(new Color(73, 53, 43));

        JComboBox<Suspect> suspectBox = new JComboBox<>();
        JButton accuseButton = new JButton("Make Final Accusation");

        JLabel scoreLabel = new JLabel("Score: " + score);
        scoreLabel.setForeground(Color.BLUE);

        bottomPanel.add(new JLabel("Choose Suspect:"));
        bottomPanel.add(suspectBox);
        bottomPanel.add(accuseButton);
        bottomPanel.add(scoreLabel);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        final boolean[] cluesViewed = {false};
        final boolean[] solved = {false};

        // LOAD FIRST CASE
        MysteryCase firstCase = (MysteryCase) caseBox.getSelectedItem();

        if (firstCase != null) {
            storyArea.setText(firstCase.getStory());

            for (Suspect s : firstCase.getSuspects()) {
                suspectBox.addItem(s);
            }
        }

        // BACK BUTTON
        backButton.addActionListener(e -> {
            frame.dispose();
            Login.showScreen();
        });
        dashboardButton.addActionListener(e -> {
        frame.dispose();
        Dashboard.showScreen(username);
        });

        // CASE SELECTION
        caseBox.addActionListener(e -> {

            MysteryCase selected =
                (MysteryCase) caseBox.getSelectedItem();

            if (selected == null) return;

            storyArea.setText(selected.getStory());
            evidenceArea.setText("");
            suspectBox.removeAllItems();

            for (Suspect s : selected.getSuspects()) {
                suspectBox.addItem(s);
            }

            cluesViewed[0] = false;
            solved[0] = false;
        });

        // INVESTIGATE CLUES
        investigateButton.addActionListener(e -> {

            MysteryCase selected =
                (MysteryCase) caseBox.getSelectedItem();

            if (selected == null) return;

            StringBuilder clues = new StringBuilder();

            for (Evidence evidence : selected.getEvidenceList()) {

                clues.append("CLUE: ")
                     .append(evidence.getName())
                     .append("\n")
                     .append(evidence.getDescription())
                     .append("\n\n");
            }

            evidenceArea.setText(clues.toString());
            cluesViewed[0] = true;
        });

        // SUSPECT STATEMENTS
        statementButton.addActionListener(e -> {

            Suspect selected =
                (Suspect) suspectBox.getSelectedItem();

            if (selected == null) return;

            JOptionPane.showMessageDialog(
                frame,
                "Suspect: " + selected.getName() +
                "\nRole: " + selected.getRole() +
                "\n\nStatement:\n" + selected.getStatement(),
                "Suspect Statement",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // FINAL ACCUSATION
        accuseButton.addActionListener(e -> {

            MysteryCase selected =
                (MysteryCase) caseBox.getSelectedItem();

            Suspect chosen =
                (Suspect) suspectBox.getSelectedItem();

            if (selected == null || chosen == null) return;

            if (!cluesViewed[0]) {
                JOptionPane.showMessageDialog(frame,
                    "Investigate the clues first!");
                return;
            }

            if (solved[0]) {
                JOptionPane.showMessageDialog(frame,
                    "You have already solved this case!");
                return;
            }

            if (chosen.getName().equals(selected.getCorrectSuspect())) {

                score += 10;
                solved[0] = true;
                scoreLabel.setText("Score: " + score);

                JOptionPane.showMessageDialog(frame,
                    "CORRECT! Mystery solved!\n" +
                    "Criminal: " + chosen.getName() +
                    "\nYou earned 10 points!");

            } else {

                JOptionPane.showMessageDialog(frame,
                    "Incorrect accusation! Study the clues again.");
            }
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}
