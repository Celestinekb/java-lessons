import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class HashDemo4 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner takeInput = new Scanner(System.in);
        AuthService authService = new AuthService(4);
        UserAccount loggedInUser = null;

        while (!authService.isBlocked() && loggedInUser == null) {
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            loggedInUser = authService.login(userName, password);

            if (loggedInUser != null) {
                System.out.println("\nLogin successful!");
                System.out.println("Name : " + loggedInUser.getFullName());
                System.out.println("Role : " + loggedInUser.getRole());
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