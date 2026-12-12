import java.util.Scanner;

public class Count{

    public static void main(){

        Scanner takeCount = new Scanner(System.in) ;

        System.out.println("Enter number :") ;

        int count = takeCount.nextInt();


        for (int i = 0; i <= count ; i++){
            System.out.println(i);
        }

    }
}