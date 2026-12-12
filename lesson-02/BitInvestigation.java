public class BitInvestigation {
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

        System.out.println("byte: " + Integer.toBinaryString(myByte).length() + " bits");
        System.out.println("short: " + Integer.toBinaryString(myShort).length() + " bits");
        System.out.println("int: " + Integer.toBinaryString(myInt).length() + " bits");
        System.out.println("long: " + Long.toBinaryString(myLong).length() + " bits");
        System.out.println("float: " + Integer.toBinaryString(Float.floatToIntBits(myFloat)).length() + " bits");
        System.out.println("double: " + Long.toBinaryString(Double.doubleToLongBits(myDouble)).length() + " bits");
        System.out.println("char: " + Integer.toBinaryString(myChar).length() + " bits");
        System.out.println("boolean: 1 bit");
        System.out.println("String: " + (myString.length() * 8) + " bits");
    }
}