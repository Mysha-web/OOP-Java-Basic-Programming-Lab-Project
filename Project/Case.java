import java.util.ArrayList;

public abstract class Case {

    private int caseId;
    private String caseName;
    private String difficulty;

    protected ArrayList<Suspect> suspects;
    protected ArrayList<Evidence> evidenceList;

    public Case(int caseId, String caseName, String difficulty) {

        this.caseId = caseId;
        this.caseName = caseName;
        this.difficulty = difficulty;

        suspects = new ArrayList<>();
        evidenceList = new ArrayList<>();
    }

    public void addSuspect(Suspect suspect) {
        suspects.add(suspect);
    }

    public void addEvidence(Evidence evidence) {
        evidenceList.add(evidence);
    }

    // Method overloading
    public void addEvidence(String name, String description) {
        evidenceList.add(new Evidence(name, description));
    }

    public ArrayList<Suspect> getSuspects() {
        return new ArrayList<>(suspects);
    }

    public ArrayList<Evidence> getEvidenceList() {
        return new ArrayList<>(evidenceList);
    }

    public int getCaseId() {
        return caseId;
    }

    public String getCaseName() {
        return caseName;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public abstract void displayCaseStory();
}