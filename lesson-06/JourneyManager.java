//a program that converts kilometers to miles with type casting,

import java.util.Scanner ;

public class JourneyManager{

    

    public static double convertToMile(int kilometer){
        return ((double)kilometer*8)/5 ;
    }

    public static int getCompletedMiles(double miles){
        return (int)miles ;
    }

    public static double getRemainingMiles(double miles){
        return miles - (int)miles;
    }

    public static void main(){

        Scanner takeKilometer = new Scanner(System.in);

        System.out.println("Enter distance in kilometer: ") ;
        int kilometer = takeKilometer.nextInt();

        double miles = convertToMile(kilometer);
        int completedMiles = getCompletedMiles(miles) ;
        double remainingMiles =getRemainingMiles(miles) ;

        System.out.println("Total miles: " + miles) ;
        System.out.println("completed miles: " + completedMiles ) ;
        System.out.println("Remaining miles: " + remainingMiles);
        
    }
}