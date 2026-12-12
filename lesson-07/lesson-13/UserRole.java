//enum constructor with parameters

enum UserRole {
    STUDENT("Student", false),
    INSTRUCTOR("Instructor", false),
    ADMIN("System Administrator", true),
    STAFF("School Staff", false);

    private final String displayName;
    private final boolean canDeleteUsers;

    UserRole(String displayName, boolean canDeleteUsers) {
        this.displayName = displayName;
        this.canDeleteUsers = canDeleteUsers;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean canDeleteUsers() {
        return canDeleteUsers;
    }
}