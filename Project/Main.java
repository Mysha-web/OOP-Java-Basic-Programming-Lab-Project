import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserManager userManager = new UserManager();
        CaseManager caseManager = new CaseManager();
        boolean running = true;

        while (running) {
            System.out.println("\n================================");
            System.out.println("      DIGITAL DETECTIVE GAME");
            System.out.println("================================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    User newUser = userManager.register(sc);
                    if (newUser != null) {
                        dashboard(sc, newUser, caseManager);
                    }
                    break;
                case "2":
                    User user = userManager.login(sc);
                    if (user != null) {
                        dashboard(sc, user, caseManager);
                    }
                    break;
                case "3":
                    System.out.println(
                        "Thank you for playing!"
                    );
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    public static void dashboard(Scanner sc, User user, CaseManager caseManager) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n======= DETECTIVE DASHBOARD =======");

            System.out.println("Welcome, " + user.getUsername());

            System.out.println("1. Start Investigation");
            System.out.println("2. View Profile");
            System.out.println("3. Logout");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    MysteryCase selectedCase = caseManager.selectCase(sc);
                    if (selectedCase != null) {
                        Investigation investigation = new Investigation(selectedCase);
                        investigation.investigate(sc);
                    }
                    break;
                case "2":
                    user.displayProfile();
                    break;
                case "3":
                    System.out.println("Logged out successfully!");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid choice!"); 
            }
        }
    }
}