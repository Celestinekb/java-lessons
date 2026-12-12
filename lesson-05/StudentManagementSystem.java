import java.util.Scanner;

public class StudentManagementSystem {
    private static final int MAX_STUDENTS = 5;
    private static final int NAME_COLUMN = 0;
    private static final int COURSE_COLUMN = 1;
    private static final int SCHOOL_COLUMN = 2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] students = new String[MAX_STUDENTS][3];
        int studentCount = 0;
        boolean running = true;

        while (running) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add a student");
            System.out.println("2. List students");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                if (studentCount == MAX_STUDENTS) {
                    System.out.println("The student list is full.");
                } else {
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Enter course: ");
                    String course = scanner.nextLine().trim();

                    System.out.print("Enter school: ");
                    String school = scanner.nextLine().trim();

                    if (name.isEmpty() || course.isEmpty() || school.isEmpty()) {
                        System.out.println("Student not added. All fields are required.");
                    } else {
                        students[studentCount][NAME_COLUMN] = name;
                        students[studentCount][COURSE_COLUMN] = course;
                        students[studentCount][SCHOOL_COLUMN] = school;
                        studentCount++;

                        System.out.println("Student added.");
                    }
                }
            } else if (choice.equals("2")) {
                if (studentCount == 0) {
                    System.out.println("There are no students to display.");
                } else {
                    System.out.println("\n--- Registered Students ---");

                    for (int i = 0; i < studentCount; i++) {
                        System.out.println(
                            (i + 1) + ". "
                                + students[i][NAME_COLUMN] + " | "
                                + students[i][COURSE_COLUMN] + " | "
                                + students[i][SCHOOL_COLUMN]
                        );
                    }
                }
            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Goodbye.");
            } else {
                System.out.println("Invalid option. Choose 1, 2, or 0.");
            }
        }

        scanner.close();
    }
}
