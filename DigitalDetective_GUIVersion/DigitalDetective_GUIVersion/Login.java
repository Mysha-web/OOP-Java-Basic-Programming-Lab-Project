
import javax.swing.*;
import java.awt.*;

public class Login {

    public static void showScreen() {

        JFrame frame = new JFrame("Detective Login");
        frame.setSize(500, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("DETECTIVE LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(135, 30, 250, 40);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(80, 110, 100, 30);
        panel.add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(190, 110, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(80, 160, 100, 30);
        panel.add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(190, 160, 200, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(170, 220, 120, 35);
        panel.add(loginButton);

        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();

            String password =
                new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                    "Please enter username and password!");

            } else if (FileHandler.checkLogin(username, password)) {

                JOptionPane.showMessageDialog(frame,
                    "Login Successful! Welcome to Digital Detective!");

                frame.dispose();

                Dashboard.showScreen(username);

            } else {

                JOptionPane.showMessageDialog(frame,
                    "Invalid username or password!");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}
