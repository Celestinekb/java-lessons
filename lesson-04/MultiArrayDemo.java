public class MultiArrayDemo {
    public static void main(String[] args) {
        String[][] students = new String[3][2];

        students[0][0] = "Sameer";
        students[0][1] = "Computer Science";

        students[1][0] = "Joyce";
        students[1][1] = "IT";

        students[2][0] = "Adam";
        students[2][1] = "Cyber Security";

        System.out.println(students[0][0] + " - " + students[0][1]);
        System.out.println(students[1][0] + " - " + students[1][1]);
        System.out.println(students[2][0] + " - " + students[2][1]);
    }
}