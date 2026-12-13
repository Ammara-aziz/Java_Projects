package task1;


public class User {

    private final int userId;
    private String username;
    private Post[] posts;

    private static final int MAX_POSTS = 10;

    public User(int userId, String username) {
        this.userId = userId;
        this.username = username;
        this.posts = new Post[MAX_POSTS];
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()) {
            this.username = username.trim();
        }
    }

    // Add a post to the first available slot
    public boolean addPost(Post post) {
        if (post == null) {
            return false;
        }

        for (int i = 0; i < posts.length; i++) {
            if (posts[i] == null) {
                posts[i] = post;
                return true;
            }
        }

        return false;
    }

    public void displayUserPosts() {
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);

        for (Post post : posts) {
            if (post != null) {
                post.displayPost();
                System.out.println();
            }
        }
    }

    // Shallow copy: shares the same Post array
    public User shallowCopy() {
        User copy = new User(userId, username);
        copy.posts = this.posts;
        return copy;
    }

    // Deep copy: creates a new array and new Post objects
    public User deepCopy() {
        User copy = new User(userId, username);

        for (int i = 0; i < posts.length; i++) {
            Post original = posts[i];

            if (original != null) {
                copy.posts[i] = new Post(
                        original.getPostId(),
                        original.getCaption(),
                        original.getLikes()
                );
            }
        }

        return copy;
    }
}

