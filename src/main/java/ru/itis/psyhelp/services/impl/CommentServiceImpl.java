package ru.itis.psyhelp.services.impl;

import ru.itis.psyhelp.daos.CommentsDao;
import ru.itis.psyhelp.models.Comment;
import ru.itis.psyhelp.services.CommentService;

import java.time.LocalDateTime;
import java.util.List;

public class CommentServiceImpl implements CommentService {

    private final CommentsDao commentsDao;

    public CommentServiceImpl(CommentsDao commentsDao) {
        this.commentsDao = commentsDao;
    }

    @Override
    public void addComment(long userId, long postId, String content) {
        Comment comment = new Comment();

        comment.setUserId(userId);
        comment.setPostId(postId);
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());

        commentsDao.save(comment);
    }

    @Override
    public List<Comment> getComments(long postId) {
        return commentsDao.findByPostId(postId);
    }

    @Override
    public void deleteComment(long commentId, long currentUserId) {
        List<Comment> comments = commentsDao.findByPostId(commentId);

        Comment target = null;
        for (Comment c : comments) {
            if (c.getId() == commentId) {
                target = c;
                break;
            }
        }

        if (target == null) {
            throw new RuntimeException("Комментарий не найден");
        }

        if (target.getUserId() != currentUserId) {
            throw new RuntimeException("Вы не можете удалить чужой комментарий");
        }

        commentsDao.delete(commentId);
    }
}
