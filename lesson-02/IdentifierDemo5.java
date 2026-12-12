

public class IdentifierDemo5{

    public static void main(String[] args){

        String $name = "Sameer" ;
        String $course = "computer science" ;
        int _marks = 98 ;
        boolean isMale = true ;

        if($name == "sameer" || $name == "Sameer" && isMale == true){

            //identifiers starting with $ or _ must be called with that exact same starting symbol.
            System.out.println($name + " with " + _marks + " is registered to study " + $course + " at Tabora boys please visist the link www.taboraboys.com") ;

        }
        else{
            System.out.println("you are not registered") ;
        }
    }
}