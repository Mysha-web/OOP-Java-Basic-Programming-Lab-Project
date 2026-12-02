
import java.util.ArrayList;

public class MysteryCase {

    private int id;
    private String title;
    private String difficulty;
    private String story;
    private String correctSuspect;

    private ArrayList<Suspect> suspects;
    private ArrayList<Evidence> evidenceList;

    public MysteryCase(int id, String title, String difficulty,
                       String story, String correctSuspect) {

        this.id = id;
        this.title = title;
        this.difficulty = difficulty;
        this.story = story;
        this.correctSuspect = correctSuspect;

        suspects = new ArrayList<>();
        evidenceList = new ArrayList<>();
    }

    public void addSuspect(Suspect suspect) {
        suspects.add(suspect);
    }

    public void addEvidence(Evidence evidence) {
        evidenceList.add(evidence);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getStory() {
        return story;
    }

    public String getCorrectSuspect() {
        return correctSuspect;
    }

    public ArrayList<Suspect> getSuspects() {
        return new ArrayList<>(suspects);
    }

    public ArrayList<Evidence> getEvidenceList() {
        return new ArrayList<>(evidenceList);
    }

    @Override
    public String toString() {
        return title + " (" + difficulty + ")";
    }
}
