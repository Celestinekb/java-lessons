

public class IdentifierDemo4{

    public static void main(String[] args){

        String $name = "Sameer" ;
        String $course = "Biological Science" ;
        int _marks = 98 ;

        if($name == "Sameer" || $course == "computer science"){

            //identifiers starting with $ or _ must be called with that exact same starting symbol.
            System.out.println($name + " with " + _marks + " is registered to study " + $course ) ;

        }
        else{
            System.out.println("you are not registered") ;
        }
    }
}