import java.util.ArrayList;
import java.util.Scanner;

public class Investigation implements Investigatable {

    private MysteryCase currentCase;
    private ArrayList<Clue> clues;

    private boolean crimeSceneVisited = false;

    public Investigation(MysteryCase currentCase) {

        this.currentCase = currentCase;

        clues = new ArrayList<>();

        clues.add(new Clue(
            "Footprints",
            "Suspicious footprints were found near the crime scene."
        ));

        clues.add(new Clue(
            "Fingerprint",
            "A fingerprint was discovered on an object."
        ));

        clues.add(new Clue(
            "Secret Note",
            "A suspicious note was found near the room."
        ));
    }

    @Override
    public void investigate(Scanner sc) {

        while (true) {

            System.out.println("\n======= INVESTIGATION MENU =======");

            System.out.println("1. Read Case Story");
            System.out.println("2. Investigate Crime Scene");
            System.out.println("3. Investigate Suspects");
            System.out.println("4. Analyze Evidence");
            System.out.println("5. Final Accusation");
            System.out.println("0. Back to Dashboard");

            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    currentCase.displayCaseStory();
                    break;

                case "2":
                    investigateCrimeScene();
                    break;

                case "3":
                    investigateSuspects();
                    break;

                case "4":
                    analyzeEvidence();
                    break;

                case "5":
                    FinalAccusation accusation =
                        new FinalAccusation();

                    accusation.makeAccusation(
                        sc,
                        currentCase
                    );

                    return;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public void investigateCrimeScene() {

        System.out.println("\n======= CRIME SCENE =======");

        for (Clue clue : clues) {
            clue.displayClue();
            System.out.println();
        }

        crimeSceneVisited = true;

        System.out.println("All clues discovered!");
    }

    public void investigateSuspects() {

        System.out.println("\n======= SUSPECTS =======");

        for (Suspect s : currentCase.getSuspects()) {

            s.displaySuspect();

            System.out.println("--------------------");
        }
    }

    public void analyzeEvidence() {

        System.out.println("\n======= EVIDENCE ANALYSIS =======");

        if (!crimeSceneVisited) {

            System.out.println(
                "Investigate the crime scene first!"
            );

            return;
        }

        for (Evidence e : currentCase.getEvidenceList()) {

            e.analyzeEvidence();

            System.out.println("--------------------");
        }
    }
}