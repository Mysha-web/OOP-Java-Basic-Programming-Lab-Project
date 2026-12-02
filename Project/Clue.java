public class Clue {

    private String clueName;
    private String description;

    public Clue(String clueName, String description) {

        this.clueName = clueName;
        this.description = description;
    }

    public void displayClue() {

        System.out.println("Clue: " + clueName);
        System.out.println("Details: " + description);
    }
}