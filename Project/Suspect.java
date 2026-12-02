public class Suspect {

    private String name;
    private String occupation;
    private String statement;

    public Suspect(String name, String occupation, String statement) {

        this.name = name;
        this.occupation = occupation;
        this.statement = statement;
    }

    public String getName() {
        return name;
    }

    public void displaySuspect() {

        System.out.println("Name: " + name);
        System.out.println("Occupation: " + occupation);
        System.out.println("Statement: " + statement);
    }
}