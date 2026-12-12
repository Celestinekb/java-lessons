import java.util.Scanner;

public class MultiArrayDemo6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] students = new String[3][3];

        for (int i = 0; i < students.length; i++) {
            System.out.println("--- Student " + (i + 1) + " ---");

            System.out.println("Enter Name:");
            students[i][0] = scanner.nextLine();

            System.out.println("Enter Course:");
            students[i][1] = scanner.nextLine();

            System.out.println("Enter School:");
            students[i][2] = scanner.nextLine();
        }

        System.out.println("\n--- Registered Students ---");

        for (int i = 0; i < students.length; i++) {
            if (students[i][2].equalsIgnoreCase("UDSM")) {
                System.out.println(students[i][0].toUpperCase() + " - " + students[i][1] + " - " + students[i][2] + " (Host Institution)");
            } else {
                System.out.println(students[i][0] + " - " + students[i][1] + " - " + students[i][2] + " (Visiting Student)");
            }
        }

        scanner.close();
    }
}