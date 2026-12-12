class StaffAccount extends UserAccount {
    public StaffAccount(String username, String hashedPassword, String fullName, UserRole role) {
        super(username, hashedPassword, fullName, role);
    }

    @Override
    public void openDashboard() {
        System.out.println("Welcome, " + getFullName() + " [" + getRole() + " Workspace]");
        System.out.println("Staff Menu: [1] View Profile  [2] Internal Notices");
    }
}