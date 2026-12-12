import java.security.NoSuchAlgorithmException;

public class AuthService {
    private User[] users = {
        new User("Antony", "75e7f407771928d66eb682d67fb3cea840c1615b2f5c3982226b6b252d3b0369"),
        new User("Adam", "2a4568c639a34cf7bd882c25fc64e9dac5fb9815721f332587cf9e27565d4134"),
        new User("Hossam", "2c0a7511d5993b3b22fffe2c0fb6af2a852654a9c4af867f643d10629970853c"),
        new User("Sameer", "d35b134165aba13a7dbd6c5bf5512059b298e108d094ab51cf47f2c3499c1cdf"),
        new User("Jacob", "08d98f301d267eebd111eb6390d4a6fcb5fdef3fd41f4431763cc72563c750f3")
    };

    private int attempts = 0;
    private int maxAttempts = 3;

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public void setMaxAttempts(int maxAttempts) {
        if (maxAttempts > 0) {
            this.maxAttempts = maxAttempts;
        }
    }

    public int getRemainingAttempts() {
        return maxAttempts - attempts;
    }

    public boolean isBlocked() {
        return attempts >= maxAttempts;
    }

    public boolean authenticate(String username, String plainPassword) throws NoSuchAlgorithmException {
        if (isBlocked()) {
            return false;
        }

        String hashedPassword = PasswordHasher.hash(plainPassword);

        for (User user : users) {
            if (user.getUsername().equals(username) && user.getHashedPassword().equals(hashedPassword)) {
                return true;
            }
        }

        attempts++;
        return false;
    }
}