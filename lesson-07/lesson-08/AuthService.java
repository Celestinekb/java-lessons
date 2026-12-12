import java.security.NoSuchAlgorithmException;

class AuthService {
    private UserRepository repository = new UserRepository();
    private int attempts = 0;
    private int maxAttempts;

    public AuthService(int maxAttempts) {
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
        UserAccount[] accounts = repository.getAllAccounts();

        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username) && account.getHashedPassword().equals(hashedPassword)) {
                return account;
            }
        }

        attempts++;
        return null;
    }
}