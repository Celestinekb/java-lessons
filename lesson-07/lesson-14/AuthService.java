import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                account.setLastLogin(LocalDateTime.now().format(formatter));
                storage.updateAccount(account);
                return account;
            }
        }

        attempts++;
        return null;
    }

    public void register(String username, String plainPassword, String fullName, UserRole role) throws NoSuchAlgorithmException {
        String hashedPassword = PasswordHasher.hash(plainPassword);
        UserAccount newAccount = switch (role) {
            case STUDENT -> new StudentAccount(username, hashedPassword, fullName);
            case INSTRUCTOR -> new InstructorAccount(username, hashedPassword, fullName);
            case ADMIN -> new AdminAccount(username, hashedPassword, fullName);
            default -> new StaffAccount(username, hashedPassword, fullName, role);
        };

        newAccount.setCreatedDate(LocalDate.now());
        newAccount.setLastLogin("Never");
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
        if (!requester.getRole().canDeleteUsers()) {
            System.out.println("Access denied: " + requester.getRole().getDisplayName() + " cannot delete accounts.");
            return false;
        }

        if (requester.getUsername().equals(targetUsername)) {
            System.out.println("Action blocked: You cannot delete your own active account.");
            return false;
        }

        return storage.deleteAccount(targetUsername);
    }
}