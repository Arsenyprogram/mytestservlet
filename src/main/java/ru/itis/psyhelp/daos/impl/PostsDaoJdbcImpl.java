package ru.itis.psyhelp.daos.impl;

import ru.itis.psyhelp.daos.PostsDao;
import ru.itis.psyhelp.models.Post;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostsDaoJdbcImpl implements PostsDao {

    private final Connection connection;

    public PostsDaoJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Post post) {
        String sql =
                "INSERT INTO posts (user_id, title, content, created_at) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, post.getUserId());
            statement.setString(2, post.getTitle());
            statement.setString(3, post.getContent());
            statement.setTimestamp(4, Timestamp.valueOf(post.getCreatedAt()));

            statement.executeUpdate();

            ResultSet keys = statement.getGeneratedKeys();
            if (keys.next()) {
                post.setId(keys.getLong(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении поста", e);
        }
    }

    @Override
    public List<Post> findAll() {
        String sql =
                "SELECT * FROM posts ORDER BY created_at DESC";

        List<Post> list = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске всех постов", e);
        }

        return list;
    }

    @Override
    public Post findById(long id) {
        String sql = "SELECT * FROM posts WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске поста по ID", e);
        }

        return null;
    }

    @Override
    public List<Post> findByUserId(long userId) {
        String sql = "SELECT * FROM posts WHERE user_id = ? ORDER BY created_at DESC";

        List<Post> list = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, userId);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске постов по userId", e);
        }

        return list;
    }

    @Override
    public void delete(long id) {
        String sql = "DELETE FROM posts WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении поста", e);
        }
    }

    private Post mapRow(ResultSet rs) throws SQLException {
        Post p = new Post();

        p.setId(rs.getLong("id"));
        p.setUserId(rs.getLong("user_id"));
        p.setTitle(rs.getString("title"));
        p.setContent(rs.getString("content"));

        Timestamp ts = rs.getTimestamp("created_at");
        p.setCreatedAt(ts != null ? ts.toLocalDateTime() : null);

        return p;
    }
}
