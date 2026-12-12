//HashSet is a data structure that does not allow duplicate values

import java.util.HashSet ;

public class HashSetDemo{

    public static void main(){

        HashSet<String> names = new HashSet<String> ();

        names.add("celestine") ;
        names.add("celestine") ;
        names.add("simon") ;
        names.add("aman") ;
        names.add("fulgens") ;
        names.add("Antony") ;

        System.out.println(names);

    }
}