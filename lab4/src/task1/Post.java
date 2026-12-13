package task1;

public class Post {

    private int postId;
    private String caption;
    private int likes;

    // Parameterized constructor
    public Post(int postId, String caption, int likes) {
        this.postId = postId;
        this.caption = caption;
        this.likes = likes;
    }

    // Getters
    public int getPostId() {
        return postId;
    }

    public String getCaption() {
        return caption;
    }

    public int getLikes() {
        return likes;
    }

    // Setters
    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    // Display post information
    public void displayPost() {
        System.out.println("Post ID: " + postId);
        System.out.println("Caption: " + caption);
        System.out.println("Likes: " + likes);
    }

    // Static method that modifies a Post object
    public static void addLikes(Post p, int count) {
        if (p != null && count > 0) {
            p.likes += count;
        }
    }
}
