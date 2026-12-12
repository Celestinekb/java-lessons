public class DataType {
    public static void main(String[] args) {
        byte myByte = 100;
        short myShort = 5000;
        int myInt = 100000;
        long myLong = 15000000000L;
        float myFloat = 5.75f;
        double myDouble = 19.99d;
        char myChar = 'A';
        boolean myBoolean = true;
        String myString = "Hello";

        System.out.println(myByte + " (" + Byte.SIZE + " bits)");
        System.out.println(myShort + " (" + Short.SIZE + " bits)");
        System.out.println(myInt + " (" + Integer.SIZE + " bits)");
        System.out.println(myLong + " (" + Long.SIZE + " bits)");
        System.out.println(myFloat + " (" + Float.SIZE + " bits)");
        System.out.println(myDouble + " (" + Double.SIZE + " bits)");
        System.out.println(myChar + " (" + Character.SIZE + " bits)");
        System.out.println(myBoolean + " (JVM-dependent)");
        System.out.println(myString + " (" + (myString.getBytes().length * 8) + " bits)");
    }
}