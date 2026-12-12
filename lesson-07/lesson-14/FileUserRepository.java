import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class FileUserRepository implements AccountStorage {
    private String filePath;

    public FileUserRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public UserAccount[] getAllAccounts() {
        List<UserAccount> loadedAccounts = new ArrayList<>();

        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                String username = parts[0].trim();
                String hash = parts[1].trim();
                String fullName = parts[2].trim();
                UserRole role = parseRole(parts[3].trim());
                LocalDate createdDate = LocalDate.parse(parts[4].trim());
                 UserAccount account = createAccountByRole(username, hash, fullName, role);
                if (parts.length >= 6) {
                    account.setCreatedDate(LocalDate.parse(parts[4].trim()));
                    account.setLastLogin(parts[5].trim());
                }
                loadedAccounts.add(account);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find user file at " + filePath);
        }

        return loadedAccounts.toArray(new UserAccount[0]);
    }

    @Override
    public void saveAccount(UserAccount account) {
        UserAccount[] existing = getAllAccounts();
        try (FileWriter writer = new FileWriter(filePath, false)) {
            for (UserAccount current : existing) {
                writer.write(formatLine(current));
            }
            writer.write(formatLine(account));
        } catch (IOException e) {
            System.out.println("Error saving user to file: " + e.getMessage());
        }
    }

    private String formatLine(UserAccount account) {
        return account.getUsername() + ","
             + account.getHashedPassword() + ","
             + account.getFullName() + ","
             + account.getRole() + ","
             + account.getCreatedDate() + ","
             + account.getLastLogin() + "\n";
    }

        private UserRole parseRole(String roleText) {
        try {
            return UserRole.valueOf(roleText.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return UserRole.STAFF;
        }
    }


    private UserAccount createAccountByRole(String username, String hash, String fullName, UserRole role) {
            return switch (role) {
            case STUDENT -> new StudentAccount(username, hash, fullName);
            case INSTRUCTOR -> new InstructorAccount(username, hash, fullName);
            case ADMIN -> new AdminAccount(username, hash, fullName);
            default -> new StaffAccount(username, hash, fullName, role);
        };
    }

    @Override
    public void updateAccount(UserAccount updatedAccount) {
        UserAccount[] allAccounts = getAllAccounts();

        try (FileWriter writer = new FileWriter(filePath, false)) {
            for (UserAccount account : allAccounts) {
                UserAccount target = account.getUsername().equals(updatedAccount.getUsername())
                        ? updatedAccount
                        : account;

                String line = target.getUsername() + ","
                            + target.getHashedPassword() + ","
                            + target.getFullName() + ","
                            + target.getRole() + ","
                            + target.getCreatedDate() + ","
                            + target.getLastLogin() + "\n";
                            
                writer.write(line);
            }
        } catch (IOException e) {
            System.out.println("Error updating user in file: " + e.getMessage());
        }
    }

    @Override
    public boolean deleteAccount(String username) {
        UserAccount[] allAccounts = getAllAccounts();
        boolean found = false;

        try (FileWriter writer = new FileWriter(filePath, false)) {
            for (UserAccount account : allAccounts) {
                if (account.getUsername().equals(username)) {
                    found = true;
                    continue;
                }

                String line = account.getUsername() + ","
                            + account.getHashedPassword() + ","
                            + account.getFullName() + ","
                            + account.getRole() + ","
                            + account.getCreatedDate() + ","
                            + account.getLastLogin() + "\n";
                writer.write(line);
            }
        } catch (IOException e) {
            System.out.println("Error deleting user from file: " + e.getMessage());
            return false;
        }

        return found;
    }
}