class AdminAccount extends UserAccount {
    public AdminAccount(String username, String hashedPassword, String fullName) {
        super(username, hashedPassword, fullName, UserRole.ADMIN);
    }

    @Override
    public void openDashboard() {
        System.out.println("Welcome, " + getFullName() + " [System Administrator Console]");
        System.out.println("Admin Menu: [1] Manage Users  [2] Reset Passwords  [3] View Security Logs");
    }
}