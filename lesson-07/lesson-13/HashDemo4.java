import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class HashDemo4 {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner takeInput = new Scanner(System.in);
        AccountStorage storage = new FileUserRepository("users.txt");
        AuthService authService = new AuthService(storage, 3);
        UserAccount loggedInUser = null;

        System.out.println("1. Login");
        System.out.println("2. Register");
        String choice = takeInput.nextLine();

        if (choice.equals("2")) {
            System.out.println("Enter New Username:");
            String newUsername = takeInput.nextLine();

            System.out.println("Enter New Password:");
            String newPassword = takeInput.nextLine();

            System.out.println("Enter Full Name:");
            String fullName = takeInput.nextLine();

            System.out.println("Select Role: [1] Student  [2] Instructor  [3] Admin  [4] Staff");
            String roleChoice = takeInput.nextLine();
            UserRole selectedRole = switch (roleChoice) {
                case "1" -> UserRole.STUDENT;
                case "2" -> UserRole.INSTRUCTOR;
                case "3" -> UserRole.ADMIN;
                default -> UserRole.STAFF;
            };

            authService.register(newUsername, newPassword, fullName, selectedRole);
            System.out.println("Registration successful! Please log in.\n");
        }

        while (!authService.isBlocked() && loggedInUser == null) {
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            loggedInUser = authService.login(userName, password);

            if (loggedInUser != null) {
                System.out.println("\nLogin successful!");
                loggedInUser.openDashboard();

                System.out.println("\nChoose an action:");
                System.out.println("1. Update Full Name");
                System.out.println("2. Change Password");
                  if (loggedInUser.getRole().canDeleteUsers()) {
                    System.out.println("3. Delete User Account");
                }
                System.out.println("0. Exit");
                String action = takeInput.nextLine();

                if (action.equals("1")) {
                    System.out.println("Enter New Full Name:");
                    String newName = takeInput.nextLine();
                    authService.updateFullName(loggedInUser, newName);
                    System.out.println("Name updated to: " + loggedInUser.getFullName());
                } else if (action.equals("2")) {
                    System.out.println("Enter New Password:");
                    String newPass = takeInput.nextLine();
                    authService.updatePassword(loggedInUser, newPass);
                    System.out.println("Password updated successfully!");
                } else if (action.equals("3") && loggedInUser.getRole().canDeleteUsers()) {
                    System.out.println("Enter Username to Delete:");
                    String targetUser = takeInput.nextLine();
                    if (authService.deleteUser(loggedInUser, targetUser)) {
                        System.out.println("User '" + targetUser + "' deleted successfully.");
                    } else {
                        System.out.println("Could not delete user '" + targetUser + "'.");
                    }
                }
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