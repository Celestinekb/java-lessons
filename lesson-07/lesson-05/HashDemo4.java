import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class HashDemo4 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner takeInput = new Scanner(System.in);
        AuthService authService = new AuthService();

        int attempts = 0;
        int maxAttempts = 3;
        boolean isLoggedIn = false;

        while (attempts < maxAttempts && !isLoggedIn) {
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            if (authService.authenticate(userName, password)) {
                isLoggedIn = true;
                System.out.println("Login successful! Welcome, " + userName + ".");
            } else {
                attempts++;
                int remaining = maxAttempts - attempts;
                if (remaining > 0) {
                    System.out.println("Invalid username or password. Attempts left: " + remaining);
                }
            }
        }

        if (!isLoggedIn) {
            System.out.println("Account blocked due to 3 failed attempts.");
        }

        takeInput.close();
    }
}