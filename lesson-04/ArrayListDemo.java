import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {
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

        System.out.println("Enter the name of Student 5:");
        students.add(enteredStudent.nextLine());


        System.out.println("\n--- Registered Students ---");
        System.out.println(students.get(0) + "\n" + students.get(1) + "\n" + students.get(2) + "\n" + students.get(3) +"\n" + students.get(4));

        enteredStudent.close();
    }
}