class InstructorAccount extends UserAccount {
    public InstructorAccount(String username, String hashedPassword, String fullName) {
        super(username, hashedPassword, fullName, UserRole.INSTRUCTOR);
    }

    @Override
    public void openDashboard() {
        System.out.println("Welcome, " + getFullName() + " [Instructor Control Panel]");
        System.out.println("Instructor Menu: [1] Manage Grades  [2] View Student Roster");
    }
}