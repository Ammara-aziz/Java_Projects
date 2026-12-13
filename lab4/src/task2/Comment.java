package task2;


public class Comment {

    private int commentId;
    private String commentText;
    private int likes;

    // Parameterized constructor
    public Comment(int commentId, String commentText, int likes) {
        this.commentId = commentId;
        this.commentText = commentText;
        this.likes = likes;
    }

    // Getters
    public int getCommentId() {
        return commentId;
    }

    public String getCommentText() {
        return commentText;
    }

    public int getLikes() {
        return likes;
    }

    // Setters
    public void setCommentId(int commentId) {
        this.commentId = commentId;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    // Display comment information
    public void displayComment() {
        System.out.println("Comment ID: " + commentId);
        System.out.println("Comment: " + commentText);
        System.out.println("Likes: " + likes);
    }

    // Static method that modifies a Comment object
    public static void addCommentLikes(Comment c, int count) {
        if (c != null && count > 0) {
            c.likes += count;
        }
    }
}

