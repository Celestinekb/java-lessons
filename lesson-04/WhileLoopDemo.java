import java.util.ArrayList;
import java.util.Scanner;

public class WhileLoopDemo {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner enteredStudent = new Scanner(System.in);

        System.out.println("Enter student name (or type 'done' to finish):");
        String name = enteredStudent.nextLine();

        while (!name.equalsIgnoreCase("done")) {
            students.add(name);
            System.out.println("Enter student name (or type 'done' to finish):");
            name = enteredStudent.nextLine();
        }

        System.out.println("\n--- Registered Students ---");

        int totalStudents = students.size();

        for (int i = 0; i < totalStudents; i++) {
            System.out.println(students.get(i));
        }

        enteredStudent.close();
    }
}