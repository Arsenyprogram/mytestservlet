package ru.itis.psyhelp.daos;

import ru.itis.psyhelp.models.User;

import java.util.List;

public interface UserDao {
    void save(User user);

    User findById(long id);

    User findByEmail(String email);

    List<User> findAll();

    void update(User user);

    void delete(long id);
}
