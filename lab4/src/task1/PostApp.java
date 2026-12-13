package task1;

public class PostApp {

    public static void main(String[] args) {

        // Create two Post objects
        Post post1 = new Post(101, "Sunset view", 10);
        Post post2 = new Post(102, "My new bike", 20);

        System.out.println("---- Post 1 ----");
        post1.displayPost();

        System.out.println("\n---- Post 2 ----");
        post2.displayPost();

        // Add 25 likes to post1
        Post.addLikes(post1, 25);

        System.out.println("\n---- Post 1 After Adding Likes ----");
        post1.displayPost();
    }
}
