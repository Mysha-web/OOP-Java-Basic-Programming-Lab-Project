
import java.util.ArrayList;

public class CaseManager {

    private ArrayList<MysteryCase> cases;

    public CaseManager() {

        cases = new ArrayList<>();

        // CASE 1
        MysteryCase case1 = new MysteryCase(
            1, "The Missing Diamond", "Easy",
            "A precious diamond disappeared from a museum last night. " +
            "Three people were present. Find the thief!",
            "Sophia"
        );

        case1.addSuspect(new Suspect(
            "John", "Security Guard",
            "I was checking the security cameras when the diamond disappeared.",
            false
        ));

        case1.addSuspect(new Suspect(
            "Sophia", "Museum Employee",
            "I was working near the diamond display, but I did not steal it.",
            true
        ));

        case1.addSuspect(new Suspect(
            "David", "Visitor",
            "I came to see the museum collection. I know nothing about the theft.",
            false
        ));

        case1.addEvidence(new Evidence(
            "Broken Glass",
            "Glass pieces were found near the display case."
        ));

        case1.addEvidence(new Evidence(
            "Security Record",
            "The security record shows suspicious activity by Sophia."
        ));

        cases.add(case1);


        // CASE 2
        MysteryCase case2 = new MysteryCase(
            2, "Murder at Midnight", "Medium",
            "A businessman was found dead in his office at midnight. " +
            "Three people had access to the office. Identify the criminal.",
            "Daniel"
        );

        case2.addSuspect(new Suspect(
            "Daniel", "Business Partner",
            "I had a disagreement with him, but I was not involved.",
            true
        ));

        case2.addSuspect(new Suspect(
            "Emma", "Secretary",
            "I left the office before midnight. I did not see anything unusual.",
            false
        ));

        case2.addSuspect(new Suspect(
            "Robert", "Driver",
            "I was waiting outside the building during that time.",
            false
        ));

        case2.addEvidence(new Evidence(
            "Bloody Knife",
            "A knife was discovered near the office desk."
        ));

        case2.addEvidence(new Evidence(
            "Footprints",
            "Footprints near the office match Daniel's shoes."
        ));

        cases.add(case2);


        // CASE 3
        MysteryCase case3 = new MysteryCase(
            3, "The Haunted Mansion", "Hard",
            "An expensive family necklace disappeared from an old mansion. " +
            "Investigate the three possible suspects.",
            "Victor"
        );

        case3.addSuspect(new Suspect(
            "Victor", "Butler",
            "I was arranging the dining room. I know nothing about the necklace.",
            true
        ));

        case3.addSuspect(new Suspect(
            "Alice", "Family Member",
            "The necklace belongs to my family. I would never take it.",
            false
        ));

        case3.addSuspect(new Suspect(
            "Peter", "Gardener",
            "I was working outside in the garden that evening.",
            false
        ));

        case3.addEvidence(new Evidence(
            "Broken Window",
            "A broken window was found in the mansion."
        ));

        case3.addEvidence(new Evidence(
            "Hidden Key",
            "A hidden key was discovered in Victor's room."
        ));

        cases.add(case3);
    }

    public ArrayList<MysteryCase> getCases() {
        return new ArrayList<>(cases);
    }
}
