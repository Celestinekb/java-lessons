//we need to compare string values not their memory location

import java.util.Scanner ;

public class UserInput2{

    public static void main(){

        Scanner inputPassWord = new Scanner (System.in) ;

        System.out.println(" Enter your password:") ;

        String $password = inputPassWord.nextLine() ;

        System.out.println("Re-enter your password:") ;

        String $reenteredPassword = inputPassWord.nextLine() ;


        if($password.equals($reenteredPassword)) {
            System.out.println("Your password match " ) ;
        } else {
            System.out.println("Your password don't match " ) ;
        }
    }
}