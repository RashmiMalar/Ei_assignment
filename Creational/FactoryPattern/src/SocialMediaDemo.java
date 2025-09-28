import java.util.Scanner;

public class SocialMediaDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the post type(Text,Image,Video,Link):");
        String type = scanner.nextLine();
        try {
            Post post = SocialMediaFactory.createPost(type);
            post.post();
        }
        catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        scanner.close();
    }
}
