import java.security.NoSuchAlgorithmException;

class AuthService {
    private AccountStorage storage;
    private int attempts = 0;
    private int maxAttempts;

    public AuthService(AccountStorage storage, int maxAttempts) {
        this.storage = storage;
        this.maxAttempts = maxAttempts;
    }

    public int getRemainingAttempts() {
        return maxAttempts - attempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public boolean isBlocked() {
        return attempts >= maxAttempts;
    }

    public UserAccount login(String username, String plainPassword) throws NoSuchAlgorithmException {
        if (isBlocked()) {
            return null;
        }

        String hashedPassword = PasswordHasher.hash(plainPassword);
        UserAccount[] accounts = storage.getAllAccounts();

        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username) && account.getHashedPassword().equals(hashedPassword)) {
                return account;
            }
        }

        attempts++;
        return null;
    }

    public void register(String username, String plainPassword, String fullName, String role) throws NoSuchAlgorithmException {
        String hashedPassword = PasswordHasher.hash(plainPassword);
        UserAccount newAccount = switch (role) {
            case "Student" -> new StudentAccount(username, hashedPassword, fullName);
            case "Instructor" -> new InstructorAccount(username, hashedPassword, fullName);
            case "Admin" -> new AdminAccount(username, hashedPassword, fullName);
            default -> new StaffAccount(username, hashedPassword, fullName, role);
        };
        storage.saveAccount(newAccount);
    }

    public void updateFullName(UserAccount account, String newFullName) {
        account.setFullName(newFullName);
        storage.updateAccount(account);
    }

    public void updatePassword(UserAccount account, String newPlainPassword) throws NoSuchAlgorithmException {
        String newHash = PasswordHasher.hash(newPlainPassword);
        account.setHashedPassword(newHash);
        storage.updateAccount(account);
    }

        public boolean deleteUser(UserAccount requester, String targetUsername) {
        if (!(requester instanceof AdminAccount)) {
            System.out.println("Access denied: Only Admins can delete accounts.");
            return false;
        }

        if (requester.getUsername().equals(targetUsername)) {
            System.out.println("Action blocked: You cannot delete your own active Admin account.");
            return false;
        }

        return storage.deleteAccount(targetUsername);
    }
}