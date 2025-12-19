package ru.itis.psyhelp.services;

import ru.itis.psyhelp.models.Comment;

import java.util.List;

public interface CommentService {

    void addComment(long userId, long postId, String content);

    List<Comment> getComments(long postId);

    void deleteComment(long commentId, long currentUserId);
}
