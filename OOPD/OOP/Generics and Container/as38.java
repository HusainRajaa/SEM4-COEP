import java.util.*;

abstract class SocialMedia {
    List<String> posts = new ArrayList<>();
    Set<String> followers = new HashSet<>();
    PriorityQueue<Post> trending = new PriorityQueue<>(
        (a, b) -> b.likes - a.likes
    );

    abstract void addPost(String post);
    abstract void addFollower(String name);
    abstract void addTrendingPost(String title, int likes);

    void showData() {
        System.out.println("Posts: " + posts);
        System.out.println("Followers: " + followers);

        Post top = trending.peek();
        if (top != null) {
            
            System.out.println("Trending: " + top.title + " (" + top.likes + " likes)");
        }
    }
}

final class UserAccount extends SocialMedia {
    void addPost(String post) {
        posts.add(post);
    }

    void addFollower(String name) {
        followers.add(name);
    }

    void addTrendingPost(String title, int likes) {

        trending.add(new Post(title, likes));

    }
}

class Post {
    String title;
    int likes;

    Post(String title, int likes) {
        this.title = title;
        this.likes = likes;
    }
}

public class as38 {
    public static void main(String[] args) {
        UserAccount u = new UserAccount();

        u.addPost("Post 1");
         u.addPost("Post 2");

         u.addFollower("UserA");
        u.addFollower("UserA");

        u.addTrendingPost("Post A", 10);


        u.addTrendingPost("Post B", 50);

        u.addTrendingPost("Post C", 30);

        u.showData();
    }
}