public class Methods {

    public static int comment = 0 ;
    
    //returns void without parameters
    public static void postComment(){
        System.out.println("such an amazing place") ;
    }

    //returns void with a parameter
    public static void postCommentWithName(String name) {
        System.out.println("Hello " + name + ", such an amazing place") ;
    }

    //returns int
    public static int addCount(){
        return comment++ ;
    }

    public static void main(){
        postComment() ;
        postCommentWithName("sameer") ;
        System.out.println(addCount());

    }
}