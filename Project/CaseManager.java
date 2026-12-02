import java.util.ArrayList;
import java.util.Scanner;

public class CaseManager {

    private ArrayList<MysteryCase> cases;

    public CaseManager() {

        cases = new ArrayList<>();

        // Case 1
        MysteryCase case1 = new MysteryCase(
            1,
            "The Missing Diamond",
            "Easy",
            "A diamond disappeared from a museum last night.",
            "Sophia"
        );

        case1.addSuspect(new Suspect(
            "John", "Security Guard",
            "I was watching the main entrance."
        ));

        case1.addSuspect(new Suspect(
            "Sophia", "Museum Employee",
            "I was near the diamond room."
        ));

        case1.addSuspect(new Suspect(
            "David", "Visitor",
            "I left the museum early."
        ));

        case1.addEvidence("Broken Glass",
            "Glass pieces were found near Sophia's desk.");

        case1.addEvidence("Security Record",
            "Sophia entered the diamond room at midnight.");

        cases.add(case1);

        // Case 2
        MysteryCase case2 = new MysteryCase(
            2,
            "Murder at Midnight",
            "Medium",
            "A businessman was found dead in his office at midnight.",
            "Daniel"
        );

        case2.addSuspect(new Suspect(
            "Daniel", "Business Partner",
            "I visited his office that night."
        ));

        case2.addSuspect(new Suspect(
            "Emma", "Secretary",
            "I went home before midnight."
        ));

        case2.addSuspect(new Suspect(
            "Robert", "Driver",
            "I was waiting outside."
        ));

        case2.addEvidence("Bloody Knife",
            "A knife was discovered in the office.");

        case2.addEvidence("Footprints",
            "Footprints were found near Daniel's room.");

        cases.add(case2);

        // Case 3
        MysteryCase case3 = new MysteryCase(
            3,
            "The Haunted Mansion",
            "Hard",
            "A valuable family necklace disappeared from an old mansion.",
            "Victor"
        );

        case3.addSuspect(new Suspect(
            "Victor", "Butler",
            "I was cleaning the mansion."
        ));

        case3.addSuspect(new Suspect(
            "Alice", "Family Member",
            "I was reading in my room."
        ));

        case3.addSuspect(new Suspect(
            "Peter", "Gardener",
            "I was working outside."
        ));

        case3.addEvidence("Broken Window",
            "The window was broken from inside.");

        case3.addEvidence("Hidden Key",
            "A key was found in Victor's room.");

        cases.add(case3);
    }

    public MysteryCase selectCase(Scanner sc) {

        while (true) {

            System.out.println("\n======= SELECT CASE =======");

            for (MysteryCase c : cases) {
                System.out.println(
                    c.getCaseId() + ". " +
                    c.getCaseName() + " (" +
                    c.getDifficulty() + ")"
                );
            }

            System.out.println("0. Back");
            System.out.print("Choose a case: ");

            String choice = sc.nextLine();

            if (choice.equals("0")) {
                return null;
            }

            for (MysteryCase c : cases) {

                if (choice.equals(String.valueOf(c.getCaseId()))) {
                    return c;
                }
            }

            System.out.println("Invalid case selection!");
        }
    }
}