//we need to compare string values not their memory location

import java.util.Scanner ;

public class ForLoop{

    public static void main(){

        Scanner inputNumber = new Scanner (System.in) ;

        System.out.println(" Enter any number:") ;
        int number = inputNumber.nextInt() ;

       
        for (int i = 0 ; i < number ; i++) {

            System.out.println(i);
        }

    }
}