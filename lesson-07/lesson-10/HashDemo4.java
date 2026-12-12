import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class HashDemo4 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner takeInput = new Scanner(System.in);
        AuthService authService = new AuthService(3);
        UserAccount loggedInUser = null;

        while (!authService.isBlocked() && loggedInUser == null) {
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            loggedInUser = authService.login(userName, password);

            if (loggedInUser != null) {
                System.out.println("\nLogin successful!");
                loggedInUser.openDashboard();
            } else if (!authService.isBlocked()) {
                System.out.println("Invalid username or password. Attempts left: " + authService.getRemainingAttempts());
            }
        }

        if (loggedInUser == null) {
            System.out.println("Account blocked due to " + authService.getMaxAttempts() + " failed attempts.");
        }

        takeInput.close();
    }
}