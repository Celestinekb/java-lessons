import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo2 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        
        Scanner enteredStudent = new Scanner(System.in);

        System.out.println("Enter the name of Student 1:");
        students.add(enteredStudent.nextLine());

        System.out.println("Enter the name of Student 2:");
        students.add(enteredStudent.nextLine());

        System.out.println("Enter the name of Student 3:");
        students.add(enteredStudent.nextLine());

        System.out.println("Enter the name of Student 4:");
        students.add(enteredStudent.nextLine());

        System.out.println("\n--- Registered Students ---");

        int totalStudents = students.size();

        for (int i = 0; i < totalStudents; i++) {
            System.out.println(students.get(i));
        }

        enteredStudent.close();
    }
}