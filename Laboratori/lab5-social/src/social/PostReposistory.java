package social;

public class PostReposistory extends GenericRepository<Post, String>{

    protected PostReposistory() {
        super(Post.class);
    }

}
