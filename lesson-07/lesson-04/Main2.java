public class Main2{
    public static void main(){
        Profile2 myProfile = new Profile2();

        System.out.println(myProfile.getUserName());

        String newPassword = myProfile.setUserName("samson");
        System.out.println(newPassword);
      
    }
}