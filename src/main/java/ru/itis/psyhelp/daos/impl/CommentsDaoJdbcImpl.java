package ru.itis.psyhelp.daos.impl;

import ru.itis.psyhelp.daos.CommentsDao;
import ru.itis.psyhelp.models.Comment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentsDaoJdbcImpl implements CommentsDao {

    private final Connection connection;

    public CommentsDaoJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Comment comment) {
        String sql =
                "INSERT INTO comments (post_id, user_id, content, created_at) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, comment.getPostId());
            statement.setLong(2, comment.getUserId());
            statement.setString(3, comment.getContent());
            statement.setTimestamp(4, Timestamp.valueOf(comment.getCreatedAt()));

            statement.executeUpdate();

            ResultSet keys = statement.getGeneratedKeys();
            if (keys.next()) {
                comment.setId(keys.getLong(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении комментария", e);
        }
    }

    @Override
    public List<Comment> findByPostId(long postId) {
        String sql = "SELECT * FROM comments WHERE post_id = ? ORDER BY created_at ASC";

        List<Comment> list = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, postId);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске комментариев по postId", e);
        }

        return list;
    }

    @Override
    public void delete(long id) {
        String sql = "DELETE FROM comments WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении комментария", e);
        }
    }

    private Comment mapRow(ResultSet rs) throws SQLException {
        Comment c = new Comment();

        c.setId(rs.getLong("id"));
        c.setPostId(rs.getLong("post_id"));
        c.setUserId(rs.getLong("user_id"));
        c.setContent(rs.getString("content"));

        Timestamp ts = rs.getTimestamp("created_at");
        c.setCreatedAt(ts != null ? ts.toLocalDateTime() : null);

        return c;
    }
}
