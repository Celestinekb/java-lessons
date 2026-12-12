
import java.util.Scanner;

public class MultiLoop{

    public static void main(){

        String[][] loginInfo = {
            {"Antony", "Antony1234"},
            {"Adam","Adam1234"},
            {"Hossam","Hossam1234"},
            {"Sameer","Sameer1234"},
            {"Jacob","Jacob1234"}
        } ;

        Scanner takeInput = new Scanner(System.in);
    
        System.out.println("Enter Username:");
        String userName = takeInput.nextLine();

        System.out.println("Enter Password:");
        String password = takeInput.nextLine();

        boolean isLoggedIn = false ;

     

        for (int row= 0 ; row < loginInfo.length ; row++){
           if(loginInfo[row][0].equals(userName)&&loginInfo[row][1].equals(password)){
            isLoggedIn=true ;
            break ;
            }
            
        }

        if (isLoggedIn){
                System.out.println("Log in successful , welcome " + userName);
            }

            else{
                System.out.println("invalid usersanem or password");
            }
    }
}