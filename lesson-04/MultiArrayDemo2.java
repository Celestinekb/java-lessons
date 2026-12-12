public class MultiArrayDemo2 {
    public static void main(String[] args) {
        String[][] students = new String[3][3];

        students[0][0] = "Sameer";
        students[0][1] = "Computer Science";
        students[0][2] = "UDSM";

        students[1][0] = "Joyce";
        students[1][1] = "IT";
        students[1][2] = "IFM";

        students[2][0] = "Adam";
        students[2][1] = "Cyber Security";
        students[2][2] = "DIT";

        System.out.println(students[0][0] + " - " + students[0][1] + " - " + students[0][2]);
        System.out.println(students[1][0] + " - " + students[1][1] + " - " + students[1][2]);
        System.out.println(students[2][0] + " - " + students[2][1] + " - " + students[2][2]);
    }
}