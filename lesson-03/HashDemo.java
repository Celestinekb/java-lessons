import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Scanner;


public class HashDemo{

    public static void main() throws NoSuchAlgorithmException{
        Scanner takeInput = new Scanner (System.in);

        System.out.println("Enter a password to hash :") ;

        String password = takeInput.nextLine();

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8)) ;
        String hashedPassword = HexFormat.of().formatHex(hashBytes) ;

        System.out.println("Hashed value: " + hashedPassword);

        takeInput.close();
    }
}