import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class HashDemo4 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner takeInput = new Scanner(System.in);
        AuthService authService = new AuthService();
        boolean isLoggedIn = false;

        while (!authService.isBlocked() && !isLoggedIn) {
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            if (authService.authenticate(userName, password)) {
                isLoggedIn = true;
                System.out.println("Login successful! Welcome, " + userName + ".");
            } else if (!authService.isBlocked()) {
                System.out.println("Invalid username or password. Attempts left: " + authService.getRemainingAttempts());
            }
        }

        if (!isLoggedIn) {
            System.out.println("Account blocked due to " + authService.getMaxAttempts() + " failed attempts.");
        }

        takeInput.close();
    }
}