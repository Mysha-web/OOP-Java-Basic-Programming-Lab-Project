
public class Suspect {

    private String name;
    private String role;
    private String statement;
    private boolean guilty;

    public Suspect(String name, String role,
                   String statement, boolean guilty) {

        this.name = name;
        this.role = role;
        this.statement = statement;
        this.guilty = guilty;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getStatement() {
        return statement;
    }

    public boolean isGuilty() {
        return guilty;
    }

    @Override
    public String toString() {
        return name + " - " + role;
    }
}
