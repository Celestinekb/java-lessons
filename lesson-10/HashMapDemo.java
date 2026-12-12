//HashMap stores key and value pair

import java.util.HashMap ;

public class HashMapDemo{

    public static void main(){

        HashMap<String,String> students = new HashMap<String,String>();


        students.put("name" , "Antony") ;
        students.put("course" , "computing science") ;

        System.out.println(students) ;    
        
    }
}