//lets make the names keys and course values

import java.util.HashMap ;

class HashMapNames {

    public static void main(){

        HashMap<String, String > namesCourse = new HashMap<>();
        namesCourse.put("Antony" ," computing Science") ;
        namesCourse.put("Joshua" , "Biological Science") ;

        System.out.println(namesCourse) ;
    }
}