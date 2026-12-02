import java.io.*;

public class FileHandler {

    private static final String FILE_NAME = "users.txt";

    public static void saveUser(User user) {

        try {
            FileWriter writer = new FileWriter(FILE_NAME, true);

            writer.write(
                user.getUsername() + "," +
                user.getPassword() + "," +
                user.getDetectiveName() + "\n"
            );

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving user!");
        }
    }

    public static boolean checkLogin(String username, String password) {

        try {
            BufferedReader reader =
                new BufferedReader(new FileReader(FILE_NAME));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 3 &&
                    data[0].equals(username) &&
                    data[1].equals(password)) {

                    reader.close();
                    return true;
                }
            }

            reader.close();

        } catch (IOException e) {
            return false;
        }

        return false;
    }
}
