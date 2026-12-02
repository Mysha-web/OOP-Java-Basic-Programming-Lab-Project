public class User {

    private String username;
    private String password;
    private String detectiveName;

    public User(String username, String password, String detectiveName) {
        this.username = username;
        this.password = password;
        this.detectiveName = detectiveName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDetectiveName() {
        return detectiveName;
    }
}
