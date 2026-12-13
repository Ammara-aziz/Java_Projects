package task2;


public class CommentApp {

    public static void main(String[] args) {

        // Create two Comment objects
        Comment comment1 = new Comment(
                1, "Beautiful picture!", 5
        );

        Comment comment2 = new Comment(
                2, "Amazing view!", 8
        );

        // Display both comments
        System.out.println("---- Comment 1 ----");
        comment1.displayComment();

        System.out.println("\n---- Comment 2 ----");
        comment2.displayComment();

        // Add 10 likes to the first comment
        Comment.addCommentLikes(comment1, 10);

        // Display the updated comment
        System.out.println("\n---- Comment 1 After Update ----");
        comment1.displayComment();
    }
}

