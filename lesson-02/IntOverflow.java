public class IntOverflow {
    public static void main(String[] args) {
        int max = 2147483647;
        System.out.println("Max: " + max);
        System.out.println("Max + 1: " + (max + 1));

        int min = -2147483648;
        System.out.println("Min: " + min);
        System.out.println("Min - 1: " + (min - 1));
    }
}