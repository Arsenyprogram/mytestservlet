package ru.itis.psyhelp.daos;

import ru.itis.psyhelp.models.Psychologist;
import java.util.List;

public interface PsychologistsDao {

    void save(Psychologist psychologist);

    void update(Psychologist psychologist);

    List<Psychologist> findAll();

    Psychologist findById(long id);

    Psychologist findByUserId(long userId);
}
