public class MysteryCase extends Case {

    private String story;
    private String correctSuspect;

    public MysteryCase(int id, String name, String difficulty, String story, String correctSuspect) {

        super(id, name, difficulty);

        this.story = story;
        this.correctSuspect = correctSuspect;
    }

    @Override
    public void displayCaseStory() {

        System.out.println("\n========== CASE STORY ==========");

        System.out.println("Case: " + getCaseName());
        System.out.println("Difficulty: " + getDifficulty());
        System.out.println(story);
    }

    public String getCorrectSuspect() {
        return correctSuspect;
    }
}