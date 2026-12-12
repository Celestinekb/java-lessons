abstract class UserAccount extends Person {
    private String username;
    private String hashedPassword;

    public UserAccount(String username, String hashedPassword, String fullName, UserRole role) {
        super(fullName, role);
        this.username = username;
        this.hashedPassword = hashedPassword;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public abstract void openDashboard();
}