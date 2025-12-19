package ru.itis.psyhelp.daos;

import ru.itis.psyhelp.models.Appointment;
import java.util.List;

public interface AppointmentDao {
    void save(Appointment appointment);
    void update(Appointment appointment);
    List<Appointment> findByClientId(long clientId);
    List<Appointment> findByPsychologistId(long psychologistId);
}
