
import java.util.ArrayList;

// C1: Comment class
class Comment {
    private User author;
    private String text;

    public Comment(User author, String text) {
        this.author = author;
        this.text = text;
    }

    public void display() {
        System.out.println("   - "
                + author.getUsername() + ": " + text);
    }
}

// Post class
class Post {
    private User owner;
    private String caption;
    private int likes;

    // C2: Store comments inside each post
    private ArrayList<Comment> comments = new ArrayList<>();

    public Post(User owner, String caption) {
        this.owner = owner;
        this.caption = caption;
        this.likes = 0;
    }

    public void like() {
        likes++;
    }

    public int getLikes() {
        return likes;
    }

    // C2: Add a comment
    public void addComment(User author, String text) {
        comments.add(new Comment(author, text));
    }

    // C3: Display the post and its comments
    public void display() {
        System.out.println(owner.getUsername() + ": "
                + caption + " (" + likes + " likes)");

        for (Comment comment : comments) {
            comment.display();
        }
    }
}

// User class
class User {
    private String username;
    private ArrayList<Post> posts = new ArrayList<>();
    private ArrayList<User> followers = new ArrayList<>();

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public Post createPost(String caption) {
        Post p = new Post(this, caption);
        posts.add(p);
        return p;
    }

    public void follow(User other) {
        if (other != this && !other.followers.contains(this)) {
            other.followers.add(this);
        }
    }

    public int getFollowerCount() {
        return followers.size();
    }

    public void showProfile() {
        System.out.println("@" + username
                + " | followers: " + getFollowerCount());

        for (Post p : posts) {
            p.display();
        }
    }
}

// C4: Main class
public class C_InstagramOOP {
    public static void main(String[] args) {

        User ali = new User("ali");
        User sara = new User("sara");
        User bilal = new User("bilal");

        Post sunset = ali.createPost("Sunset at Lahore Fort");

        sunset.like();
        sunset.like();

        sara.follow(ali);
        bilal.follow(ali);

        sunset.addComment(sara, "Beautiful view!");
        sunset.addComment(bilal, "When was this?");

        ali.showProfile();

        // Compile error because likes is private:
        // sunset.likes = -50;
    }
}
