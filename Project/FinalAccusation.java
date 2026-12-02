import java.util.Scanner;

public class FinalAccusation {

    public void makeAccusation( Scanner sc, MysteryCase currentCase ) {

        System.out.println("\n======= FINAL ACCUSATION =======");

        System.out.println("Select the criminal:");

        for (Suspect s : currentCase.getSuspects()) {
            System.out.println("- " + s.getName());
        }

        System.out.println("0. Back");

        System.out.print("Enter suspect name: ");

        String answer = sc.nextLine();

        if (answer.equals("0")) {
            System.out.println("Returning to investigation...");
            return;
        }

        int score;

        if (answer.equalsIgnoreCase(
            currentCase.getCorrectSuspect()
        )) {

            System.out.println("\nCongratulations!");
            System.out.println("You solved the mystery!");

            score = 100;

        } else {

            System.out.println("\nWrong accusation!");
            System.out.println("The mystery remains unsolved.");

            score = 0;
        }

        System.out.println("Your score: " + score);

        ScoreManager manager = new ScoreManager();

        manager.saveScore(score);
    }
}