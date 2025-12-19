package ru.itis.psyhelp.services;

import ru.itis.psyhelp.models.Psychologist;

import java.util.List;

public interface PsychologistService {

    void create(Psychologist psychologist);

    void update(Psychologist psychologist);

    List<Psychologist> findAll();

    Psychologist findById(long id);

    Psychologist findByUserId(long userId);

    void verifyPsychologist(long psychologistId);
}
