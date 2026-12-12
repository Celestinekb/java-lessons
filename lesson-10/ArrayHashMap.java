// we want to store multiple students taking multiple courses in an arrayList of a HashMap

import java.util.ArrayList ;
import java.util.HashMap ;

public class ArrayHashMap{

    public static void main(){

        ArrayList< HashMap<String ,String>> studentList= new ArrayList<>() ;
        HashMap<String,String> student1 = new HashMap<String, String> () ;

        student1.put("name" , "Sameer") ;
        student1.put("course" , "computer science") ;
        studentList.add(student1) ;
        
        HashMap <String, String> student2 = new HashMap <String, String> ();
        student2.put("name" , "Joyce") ;
        student2.put("course" , "Accounts ") ;
        studentList.add(student2) ;

        HashMap <String, String> student3 = new HashMap < String , String > () ;
        student3.put("name" , " Antony") ;
        student3.put("course", "biology") ;
        studentList.add(student3) ;

        System.out.println(studentList) ;
    }
}
