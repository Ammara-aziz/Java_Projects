package mids_practice.Student;
class Post {
    String caption;
    int likes;

    Post(String caption, int likes) {
        this.caption = caption;
        this.likes = likes;
    }

    void display() {
        System.out.println(caption + " -> " + likes + " likes");
    }

}

public class Main {

    // Returning an object from a method
    static Post createWelcomePost() {
        return new Post("Welcome to my page!", 0);
    }

    public static void main(String[] args) {
        Post firstPost = createWelcomePost();
        System.out.println(firstPost.caption + " -> " + firstPost.likes + " likes");
        Post[] posts = new Post[3];
        posts[0] = new Post("Morning Walk", 12);
        posts[2] = new Post("Sunset ",34);
        for (int i = 0; i < posts.length; i++) {
            posts[i].display();
        }
    }
}
