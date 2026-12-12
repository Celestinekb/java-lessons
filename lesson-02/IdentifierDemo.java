import java.util.Scanner ;

public class IdentifierDemo{

    public static void main(){

        String $name = "Sameer" ;
        String $course = "computer science" ;
        boolean isRegistered = true ;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your marks:") ;

        int _marks = scanner.nextInt();

        if (_marks >= 80) {
            System.out.println("A") ;
        }
        else if(_marks >= 70){
            System.out.println("B");
        }

        else if (_marks >= 60){
            System.out.println("C");
        }

        else if (_marks>= 50){
            System.out.println("D");
        } 
        else if(_marks>=40){
            System.out.println("E");
        }
        else{
            System.out.println("failed");
        }
    }

}