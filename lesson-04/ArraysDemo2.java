import java.util.Scanner;

public class ArraysDemo2 {
    public static void main(String[] args) {
        String[] students = new String[3];

        Scanner enteredStudent = new Scanner(System.in);

        System.out.println("Enter the name of Student 1:");
        students[0] = enteredStudent.nextLine();

        System.out.println("Enter the name of Student 2:");
        students[1] = enteredStudent.nextLine();

        System.out.println("Enter the name of Student 3:");
        students[2] = enteredStudent.nextLine();

        System.out.println("Enter the name of Student 4:");
        students[3] = enteredStudent.nextLine();

        System.out.println("\n--- Registered Students ---");
        System.out.println(students[0] + "\n" + students[1] + "\n" + students[2] + "\n" + students[3]);
        
        enteredStudent.close();
    }
}