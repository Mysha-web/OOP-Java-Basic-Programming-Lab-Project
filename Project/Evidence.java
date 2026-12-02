public class Evidence {

    private String evidenceName;
    private String description;

    public Evidence(String evidenceName, String description) {

        this.evidenceName = evidenceName;
        this.description = description;
    }

    public void analyzeEvidence() {

        System.out.println("\nEvidence: " + evidenceName);
        System.out.println("Analysis: " + description);
    }
}