import java.util.ArrayList;
import java.util.Collections;

public class ListSorting{

    public static void main(){

        ArrayList<String> countries = new ArrayList<String>();
        countries.add("USA");
        countries.add("Canada");
        countries.add("Mexico");
        countries.add("Brazil");
        countries.add("Tanzania");
        countries.add("India");


        Collections.sort(countries);
        System.out.println("Countries in alphabetical order: " + countries);

        //lets iterate through the list and print each country
        System.out.println("Iterating through the list of countries:");
        for(String country : countries){
            System.out.println(country);
        }
    }
}