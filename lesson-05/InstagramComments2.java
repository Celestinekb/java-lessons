import java.util.ArrayList;
import java.util.Scanner;

public class InstagramComments2 {
    public static void main(String[] args) {
        ArrayList<String> comments = new ArrayList<String>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a comment (or type 'exit' to finish): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            comments.add(input);
        }

        System.out.println("\nComments entered:");
        for (String comment : comments) {
            System.out.println("- " + comment);
        }

        scanner.close();
    }
}