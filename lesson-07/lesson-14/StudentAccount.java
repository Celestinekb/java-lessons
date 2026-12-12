class StudentAccount extends UserAccount {
    public StudentAccount(String username, String hashedPassword, String fullName) {
        super(username, hashedPassword, fullName, UserRole.STUDENT);
    }

    @Override
    public void openDashboard() {
        System.out.println("Welcome, " + getFullName() + " [Student Portal]");
        System.out.println("Student Menu: [1] View Courses  [2] Submit Assignment");
    }
}