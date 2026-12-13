
public class B_InstagramProcedural {

    static String[] usernames = new String[100];
    static int[] followerCounts = new int[100];
    static int userCount = 0;

    static String[] postOwners = new String[1000];
    static String[] postCaptions = new String[1000];
    static int[] postLikes = new int[1000];
    static int postCount = 0;

    // Each post can store up to 10 comments
    static String[][] commentAuthors = new String[1000][10];
    static String[][] commentTexts = new String[1000][10];
    static int[] commentCounts = new int[1000];

    static void addUser(String username) {
        usernames[userCount] = username;
        followerCounts[userCount] = 0;
        userCount++;
    }

    static void createPost(String owner, String caption) {
        postOwners[postCount] = owner;
        postCaptions[postCount] = caption;
        postLikes[postCount] = 0;
        postCount++;
    }

    static void likePost(int postIndex) {
        postLikes[postIndex]++;
    }

    // B1: Follow a user
    static void followUser(String follower, String followee) {
        if (follower.equals(followee)) {
            return;
        }

        int followerIndex = -1;
        int followeeIndex = -1;

        for (int i = 0; i < userCount; i++) {
            if (usernames[i].equals(follower)) {
                followerIndex = i;
            }
            if (usernames[i].equals(followee)) {
                followeeIndex = i;
            }
        }

        if (followerIndex != -1 && followeeIndex != -1) {
            followerCounts[followeeIndex]++;
        }
    }

    // B2: Add a comment to a post
    static void addComment(int postIndex, String author, String text) {
        if (postIndex < 0 || postIndex >= postCount) {
            return;
        }

        if (commentCounts[postIndex] >= 10) {
            return;
        }

        int index = commentCounts[postIndex];

        commentAuthors[postIndex][index] = author;
        commentTexts[postIndex][index] = text;
        commentCounts[postIndex]++;
    }

    // Display posts with followers and comments
    static void printPostsOf(String owner) {

        for (int i = 0; i < userCount; i++) {
            if (usernames[i].equals(owner)) {
                System.out.println("@" + owner
                        + " | followers: " + followerCounts[i]);
                break;
            }
        }

        for (int i = 0; i < postCount; i++) {
            if (postOwners[i].equals(owner)) {
                System.out.println(postOwners[i] + ": "
                        + postCaptions[i] + " ("
                        + postLikes[i] + " likes)");

                for (int j = 0; j < commentCounts[i]; j++) {
                    System.out.println("   - "
                            + commentAuthors[i][j] + ": "
                            + commentTexts[i][j]);
                }
            }
        }
    }

    // B3: Test the extended procedural system
    public static void main(String[] args) {

        addUser("ali");
        addUser("sara");
        addUser("bilal");

        createPost("ali", "Sunset at Lahore Fort");

        likePost(0);
        likePost(0);

        followUser("sara", "ali");
        followUser("bilal", "ali");

        addComment(0, "sara", "Beautiful view!");
        addComment(0, "bilal", "When was this?");

        printPostsOf("ali");
    }
}
