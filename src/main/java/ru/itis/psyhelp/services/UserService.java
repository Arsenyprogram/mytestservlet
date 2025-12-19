package ru.itis.psyhelp.services;

import ru.itis.psyhelp.dtos.UserDTO;
import ru.itis.psyhelp.dtos.UserLoginDTO;
import ru.itis.psyhelp.dtos.UserRegistrationDTO;
import ru.itis.psyhelp.models.User;

import java.util.List;

public interface UserService {
    void register(UserRegistrationDTO registrationDTO);

    UserDTO findById(long id);


    User login(UserLoginDTO dto);

    List<UserDTO> findAll();

    void deleteUser(long id);
}
