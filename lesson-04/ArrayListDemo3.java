import java.util.Scanner;

public class ArrayListDemo3 {
    public static void main(String[] args) {
        Scanner enteredStudent = new Scanner(System.in);

        System.out.println("How many students do you want to enter?");
        int numberOfStudents = enteredStudent.nextInt();
        enteredStudent.nextLine();

        String[] students = new String[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("Enter the name of Student " + (i + 1) + ":");
            students[i] = enteredStudent.nextLine();
        }

        System.out.println("\n--- Registered Students ---");

        int totalStudents = students.length;

        for (int i = 0; i < totalStudents; i++) {
            System.out.println(students[i]);
        }

        enteredStudent.close();
    }
}