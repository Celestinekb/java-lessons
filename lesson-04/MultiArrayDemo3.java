public class MultiArrayDemo3 {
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

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i][0] + " - " + students[i][1] + " - " + students[i][2]);
        }
    }
}