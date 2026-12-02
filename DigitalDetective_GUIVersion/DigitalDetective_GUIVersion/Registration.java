import javax.swing.*;
import java.awt.*;

public class Registration {

    public static void showScreen() {

        JFrame frame = new JFrame("Detective Registration");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("CREATE YOUR ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setBounds(100, 35, 350, 40);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(70, 120, 120, 30);
        panel.add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(200, 120, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(70, 175, 120, 30);
        panel.add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(200, 175, 200, 30);
        panel.add(passwordField);

        JLabel nameLabel = new JLabel("Detective Name:");
        nameLabel.setBounds(70, 230, 120, 30);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 230, 200, 30);
        panel.add(nameField);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(170, 290, 150, 35);
        panel.add(registerButton);

        JButton loginButton = new JButton("Already Registered? Login");
        loginButton.setBounds(125, 340, 250, 30);
        panel.add(loginButton);

        registerButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String detectiveName = nameField.getText().trim();

            if (username.isEmpty() || password.isEmpty()
                    || detectiveName.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                    "Please fill in all fields!");

            } else {

                User user = new User(
                    username, password, detectiveName
                );

                FileHandler.saveUser(user);

                JOptionPane.showMessageDialog(frame,
                    "Registration successful!");

                usernameField.setText("");
                passwordField.setText("");
                nameField.setText("");
            }
        });

        loginButton.addActionListener(e -> {
            frame.dispose();
            Login.showScreen();
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}
