//a program that converts kilometers to miles with type casting

import java.util.Scanner ;

public class KilometerToMile2{

    public static double convertToMile(int kilometer){
        return ((double)kilometer*8)/5 ;
    }

    public static void main(){

        Scanner takeKilometer = new Scanner(System.in);

        System.out.println("Enter an integer: ") ;
        int kilometerInt = takeKilometer.nextInt();

        System.out.println(convertToMile(kilometerInt)) ;
    }


}