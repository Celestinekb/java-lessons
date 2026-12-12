import java.util.ArrayList;

public class InstagramComments {
    public static void main(String[] args) {
        ArrayList<String> comments = new ArrayList<>();
        comments.add("Nice photo bro!");
        comments.add("Where in Dar was this taken?");
        comments.add("BUY FOLLOWERS CHEAP CLICK LINK");
        comments.add("Fire");

        System.out.println("--- Raw List Dump ---");
        System.out.println(comments);

        System.out.println("\n--- Real Comment Section ---");
        for (String comment : comments) {
            if (comment.contains("BUY FOLLOWERS")) {
                continue;
            }

            System.out.println(comment);
            System.out.println("Like Reply");
            System.out.println("--------------------");
        }
    }
}