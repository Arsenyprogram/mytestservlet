package ru.itis.psyhelp.services;

import ru.itis.psyhelp.models.Post;

import java.util.List;

public interface PostService {

    void createPost(long userId, String title, String content);

    List<Post> getAllPosts();
}
