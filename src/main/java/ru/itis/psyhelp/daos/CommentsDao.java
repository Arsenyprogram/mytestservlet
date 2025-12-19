package ru.itis.psyhelp.daos;

import ru.itis.psyhelp.models.Comment;

import java.util.List;

public interface CommentsDao {

    void save(Comment comment);

    List<Comment> findByPostId(long postId);

    void delete(long id);
}
