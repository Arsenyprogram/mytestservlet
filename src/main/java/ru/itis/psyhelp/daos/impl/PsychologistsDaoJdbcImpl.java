package ru.itis.psyhelp.daos.impl;

import ru.itis.psyhelp.daos.PsychologistsDao;
import ru.itis.psyhelp.models.Psychologist;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PsychologistsDaoJdbcImpl implements PsychologistsDao {

    private final Connection connection;

    public PsychologistsDaoJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Psychologist psychologist) {
        String sql = "INSERT INTO psychologists (user_id, experience, cost, verified) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, psychologist.getUserId());
            statement.setString(2, psychologist.getExperience());
            statement.setDouble(3, psychologist.getCost());
            statement.setBoolean(4, psychologist.isVerified());

            statement.executeUpdate();

            ResultSet keys = statement.getGeneratedKeys();
            if (keys.next()) {
                psychologist.setId(keys.getLong(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении карточки психолога", e);
        }
    }

    @Override
    public void update(Psychologist psychologist) {
        String sql = "UPDATE psychologists SET experience = ?, cost = ?, verified = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, psychologist.getExperience());
            statement.setDouble(2, psychologist.getCost());
            statement.setBoolean(3, psychologist.isVerified());
            statement.setLong(4, psychologist.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении карточки психолога", e);
        }
    }

    @Override
    public List<Psychologist> findAll() {
        String sql =
                "SELECT p.*, u.name AS doctor_name " +
                        "FROM psychologists p " +
                        "JOIN users u ON u.id = p.user_id " +
                        "ORDER BY p.id";

        List<Psychologist> list = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске всех психологов", e);
        }

        return list;
    }

    @Override
    public Psychologist findById(long id) {
        String sql =
                "SELECT p.*, u.name AS doctor_name " +
                        "FROM psychologists p " +
                        "JOIN users u ON u.id = p.user_id " +
                        "WHERE p.id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске психолога по ID", e);
        }

        return null;
    }

    @Override
    public Psychologist findByUserId(long userId) {
        String sql =
                "SELECT p.*, u.name AS doctor_name " +
                        "FROM psychologists p " +
                        "JOIN users u ON u.id = p.user_id " +
                        "WHERE p.user_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, userId);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске психолога по userId", e);
        }

        return null;
    }

    private Psychologist mapRow(ResultSet rs) throws SQLException {
        Psychologist p = new Psychologist();

        p.setId(rs.getLong("id"));
        p.setUserId(rs.getLong("user_id"));
        p.setExperience(rs.getString("experience"));
        p.setCost(rs.getDouble("cost"));
        p.setVerified(rs.getBoolean("verified"));
        p.setName(rs.getString("doctor_name"));

        return p;
    }
}
