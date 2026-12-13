package task1;


public class UserApp {

    public static void main(String[] args) {

        User user1 = new User(1, "Alice");

        Post post1 = new Post(101, "Sunset", 10);
        Post post2 = new Post(102, "My bike", 20);

        user1.addPost(post1);
        user1.addPost(post2);

        // Shallow copy
        User shallow = user1.shallowCopy();

        // Deep copy
        User deep = user1.deepCopy();

        // Modify the original post
        Post.addLikes(post1, 5);

        System.out.println("---- Original User ----");
        user1.displayUserPosts();

        System.out.println("---- Shallow Copy ----");
        shallow.displayUserPosts();

        System.out.println("---- Deep Copy ----");
        deep.displayUserPosts();
    }
}

