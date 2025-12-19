package ru.itis.psyhelp.services.impl;

import ru.itis.psyhelp.daos.AppointmentDao;
import ru.itis.psyhelp.models.Appointment;
import ru.itis.psyhelp.services.AppointmentService;

import java.util.List;

public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentDao appointmentDao;

    public AppointmentServiceImpl(AppointmentDao appointmentDao) {
        this.appointmentDao = appointmentDao;
    }

    @Override
    public void create(Appointment appointment) {
        appointment.setStatus("Забронирована");
        appointmentDao.save(appointment);
    }
    @Override
    public void update(Appointment appointment) {
        appointmentDao.update(appointment);
    }

    @Override
    public List<Appointment> getByClientId(long clientId) {
        return appointmentDao.findByClientId(clientId);
    }
}
