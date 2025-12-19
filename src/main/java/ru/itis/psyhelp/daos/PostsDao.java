package ru.itis.psyhelp.daos;

import ru.itis.psyhelp.models.Post;

import java.util.List;

public interface PostsDao {

    void save(Post post);

    List<Post> findAll();

    Post findById(long id);

    List<Post> findByUserId(long userId);

    void delete(long id);
}
