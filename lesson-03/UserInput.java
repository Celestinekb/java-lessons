//we need to compare string values not their memory location

import java.util.Scanner ;

public class UserInput{

    public static void main(String[] args){

        Scanner inputName = new Scanner (System.in) ;

        System.out.println(" Enter your name:") ;

        int $name = inputName.nextInt();

        System.out.println("Hello " + $name + 12) ;

    }
}