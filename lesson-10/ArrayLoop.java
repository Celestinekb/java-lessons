import java.util.ArrayList ;

public class ArrayLoop {

    public static void main(){

        ArrayList<String> names = new ArrayList<>();
        names.add("simon");
        names.add("Antony");
        names.add("john");

        System.out.println(names) ;
        System.out.println(names.get(0));

        for (int i = 0 ; i < names.size() ; i ++){
            System.out.println(names.get(i)) ;
        }
    }
}