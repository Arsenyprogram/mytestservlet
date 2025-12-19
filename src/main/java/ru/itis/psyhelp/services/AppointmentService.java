package ru.itis.psyhelp.services;

import ru.itis.psyhelp.models.Appointment;
import java.util.List;

public interface AppointmentService {
    void create(Appointment appointment);
    void update(Appointment appointment);
    List<Appointment> getByClientId(long clientId);

}
