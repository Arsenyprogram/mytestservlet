package ru.itis.psyhelp.daos.impl;

import ru.itis.psyhelp.daos.AppointmentDao;
import ru.itis.psyhelp.models.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDaoJdbcImpl implements AppointmentDao {

    private final Connection connection;

    public AppointmentDaoJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Appointment appointment) {
        String sql = "INSERT INTO appointments (user_id, psychologist_id, appointment_time, status) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, appointment.getUserId());
            stmt.setLong(2, appointment.getPsychologistId());
            stmt.setTimestamp(3, Timestamp.valueOf(appointment.getDateTime()));
            stmt.setString(4, appointment.getStatus());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                appointment.setId(rs.getLong(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении записи", e);
        }
    }

    @Override
    public void update(Appointment appointment) {
        String sql = "UPDATE appointments SET user_id = ?, psychologist_id = ?, appointment_time = ?, status = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, appointment.getUserId());
            stmt.setLong(2, appointment.getPsychologistId());
            stmt.setTimestamp(3, Timestamp.valueOf(appointment.getDateTime()));
            stmt.setString(4, appointment.getStatus());
            stmt.setLong(5, appointment.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении записи", e);
        }
    }

    @Override
    public List<Appointment> findByClientId(long clientId) {
        String sql = "SELECT * FROM appointments WHERE user_id = ? ORDER BY appointment_time DESC";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, clientId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<Appointment> findByPsychologistId(long psychologistId) {
        String sql = "SELECT * FROM appointments WHERE psychologist_id = ? ORDER BY appointment_time DESC";
        List<Appointment> list = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, psychologistId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    private Appointment mapRow(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getLong("id"));
        appointment.setUserId(rs.getLong("user_id"));
        appointment.setPsychologistId(rs.getLong("psychologist_id"));
        appointment.setDateTime(rs.getTimestamp("appointment_time").toLocalDateTime());
        appointment.setStatus(rs.getString("status"));
        return appointment;
    }
}
