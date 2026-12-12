//a program that converts kilometers to miles

import java.util.Scanner ;

public class KilometerToMile{

    public static int convertToMile(int kilometer){
        return (kilometer*8)/5 ;
    }

    public static float convertToMile(float kilometer){
        return (kilometer*8)/5 ;
    }

    public static double convertToMile(double kilometer){
        return (kilometer*8)/5 ;
    }

    public static void main(){

        Scanner takeKilometer = new Scanner(System.in);

        System.out.println("Enter an integer: ") ;
        int kilometerInt = takeKilometer.nextInt();

        System.out.println("Enter a float: ");
        float kilometerFloat = takeKilometer.nextFloat() ;

        System.out.println("Enter a double: ") ;
        double kilometerDouble = takeKilometer.nextDouble() ;
        
        System.out.println(kilometerInt) ;
        System.out.println(kilometerFloat);
        System.out.println(kilometerDouble);

    }


}