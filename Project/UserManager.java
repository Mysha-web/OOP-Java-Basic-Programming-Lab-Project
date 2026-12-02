import java.io.*;
import java.util.Scanner;

public class UserManager {

    private final String FILE_NAME = "users.txt";

    public User register(Scanner sc) {

        System.out.println("\n--- REGISTRATION ---");

        System.out.print("Enter username (0 to go back): ");
        String username = sc.nextLine();

        if (username.equals("0")) {
            return null;
        }

        if (username.contains("|")) {
            System.out.println("Invalid username.");
            return null;
        }

        if (userExists(username)) {
            System.out.println("Username already exists!");
            return null;
        }

        String password;

while (true) {

    System.out.print("Enter password: ");
    password = sc.nextLine();

    if (validatePassword(password)) {

        System.out.println("Password accepted!");
        break;

    } else {

        System.out.println("Invalid password!");
        System.out.println("Password must contain:");
        System.out.println("- At least 6 characters");
        System.out.println("- At least one uppercase letter");
        System.out.println("- At least one lowercase letter");
    }
}

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(username + "|" + password + "\n");
            fw.close();

            System.out.println("Registration successful!");

            return new User(username, password);

        } catch (IOException e) {
            System.out.println("Error saving user!");
        }

        return null;
    }

    public boolean validatePassword(String password) {

    boolean hasUppercase = false;
    boolean hasLowercase = false;

    for (int i = 0; i < password.length(); i++) {

        char ch = password.charAt(i);

        if (Character.isUpperCase(ch)) {
            hasUppercase = true;
        }

        if (Character.isLowerCase(ch)) {
            hasLowercase = true;
        }
    }

    if (password.length() >= 6 && hasUppercase && hasLowercase) {

        return true;
    }

    return false;
}

    public User login(Scanner sc) {

        System.out.println("\n--- LOGIN ---");

        System.out.print("Username (0 to go back): ");
        String username = sc.nextLine();

        if (username.equals("0")) {
            return null;
        }

        System.out.print("Password: ");
        String password = sc.nextLine();

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 2 &&
                    data[0].equals(username) &&
                    data[1].equals(password)) {

                    br.close();

                    System.out.println("Login successful!");

                    return new User(username, password);
                }
            }

            br.close();

        } catch (IOException e) {
            System.out.println("User file not found. Please register first.");
        }

        System.out.println("Incorrect username or password!");

        return null;
    }

    private boolean userExists(String username) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 2 && data[0].equals(username)) {
                    br.close();
                    return true;
                }
            }

            br.close();

        } catch (IOException e) {
            return false;
        }

        return false;
    }
}