//Open/Closed Principle in practice: You can add an AdminAccount later without touching AuthService or HashDemo4.

class UserAccount extends Person {
    
    private String username;
    private String hashedPassword;

    public UserAccount(String username, String hashedPassword, String fullName, String role) {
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

    public void openDashboard(){
        System.out.println("Welcome, " + getFullName() + " (" + getRole() + ")");
        System.out.println("Standard Menu: [1] View Profile");
    }
}