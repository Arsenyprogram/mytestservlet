package ru.itis.psyhelp.services.impl;

import ru.itis.psyhelp.daos.PsychologistsDao;
import ru.itis.psyhelp.models.Psychologist;
import ru.itis.psyhelp.services.PsychologistService;

import java.util.List;

public class PsychologistServiceImpl implements PsychologistService {

    private final PsychologistsDao psychologistsDao;

    public PsychologistServiceImpl(PsychologistsDao psychologistsDao) {
        this.psychologistsDao = psychologistsDao;
    }

    @Override
    public void create(Psychologist psychologist) {
        psychologistsDao.save(psychologist);
    }

    @Override
    public void update(Psychologist psychologist) {
        psychologistsDao.update(psychologist);
    }

    @Override
    public List<Psychologist> findAll() {
        return psychologistsDao.findAll();
    }

    @Override
    public Psychologist findById(long id) {
        return psychologistsDao.findById(id);
    }

    @Override
    public Psychologist findByUserId(long userId) {
        return psychologistsDao.findByUserId(userId);
    }

    public void verifyPsychologist(long psychologistId) {
        Psychologist psychologist = psychologistsDao.findById(psychologistId);
        if (psychologist != null) {
            psychologist.setVerified(true);
            psychologistsDao.update(psychologist);
        }
    }

}
