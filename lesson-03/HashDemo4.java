import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Scanner;


public class HashDemo4{

    public static String passwordToHash(String password) throws NoSuchAlgorithmException{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8)) ;
        String hashedPassword = HexFormat.of().formatHex(hashBytes) ;

        return hashedPassword ;
    }

    public static void main() throws NoSuchAlgorithmException{

         String[][] loginInfo = {
            {"Antony", "75e7f407771928d66eb682d67fb3cea840c1615b2f5c3982226b6b252d3b0369"},
            {"Adam","2a4568c639a34cf7bd882c25fc64e9dac5fb9815721f332587cf9e27565d4134"},
            {"Hossam","2c0a7511d5993b3b22fffe2c0fb6af2a852654a9c4af867f643d10629970853c"},
            {"Sameer","d35b134165aba13a7dbd6c5bf5512059b298e108d094ab51cf47f2c3499c1cdf"},
            {"Jacob","08d98f301d267eebd111eb6390d4a6fcb5fdef3fd41f4431763cc72563c750f3"}
        } ;

        Scanner takeInput = new Scanner (System.in);

        int attempts = 0 ;
        int maxAttempts = 3;
        boolean isLoggedIn = false ;

        while(attempts < maxAttempts && !isLoggedIn){
            System.out.println("Enter Username:");
            String userName = takeInput.nextLine();

            System.out.println("Enter Password:");
            String password = takeInput.nextLine();

            String hashedPassword = passwordToHash(password) ;


            for (int row= 0 ; row < loginInfo.length ; row++){
            if(loginInfo[row][0].equals(userName)&&loginInfo[row][1].equals(hashedPassword)){
                isLoggedIn=true ;
                break ;
                }
                
            }

            if (!isLoggedIn){
                attempts ++ ;
                int remaining = maxAttempts - attempts ;
                if(remaining>0){
                    System.out.println("invalid username or password .Attempts left " + remaining);
                }
             }
        }

               if (!isLoggedIn){
                System.out.println("Account blocked due to 3 failed attempts ") ;
               }

               takeInput.close();

    }
}
