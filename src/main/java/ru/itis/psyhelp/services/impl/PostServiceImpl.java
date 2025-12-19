package ru.itis.psyhelp.services.impl;

import ru.itis.psyhelp.daos.PostsDao;
import ru.itis.psyhelp.models.Post;
import ru.itis.psyhelp.services.PostService;

import java.time.LocalDateTime;
import java.util.List;

public class PostServiceImpl implements PostService {

    private final PostsDao postsDao;

    public PostServiceImpl(PostsDao postsDao) {
        this.postsDao = postsDao;
    }

    @Override
    public void createPost(long userId, String title, String content) {
        Post post = new Post();
        post.setUserId(userId);
        post.setTitle(title);
        post.setContent(content);
        post.setCreatedAt(LocalDateTime.now());

        postsDao.save(post);
    }

    @Override
    public List<Post> getAllPosts() {
        return postsDao.findAll();
    }

}
