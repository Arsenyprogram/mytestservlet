package ru.itis.psyhelp.services.impl;

import ru.itis.psyhelp.daos.UserDao;
import ru.itis.psyhelp.dtos.UserDTO;
import ru.itis.psyhelp.dtos.UserLoginDTO;
import ru.itis.psyhelp.dtos.UserRegistrationDTO;
import ru.itis.psyhelp.models.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.itis.psyhelp.services.UserService;

import java.util.List;
import java.util.stream.Collectors;

public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public void register(UserRegistrationDTO registrationDTO) {
        User existingUser = userDao.findByEmail(registrationDTO.getEmail());
        if (existingUser != null) {
            throw new IllegalArgumentException("Пользователь с таким email уже существует");
        }

        String hashedPassword = passwordEncoder.encode(registrationDTO.getPassword());

        User user = new User();
        user.setEmail(registrationDTO.getEmail());
        user.setPassword(hashedPassword);
        user.setName(registrationDTO.getName());
        user.setRole(registrationDTO.getRole());

        userDao.save(user);
    }

    @Override
    public UserDTO findById(long id) {
        User user = userDao.findById(id);
        if (user == null) {
            return null;
        }
        return mapToDTO(user);
    }

    @Override
    public List<UserDTO> findAll() {
        return userDao.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(long id) {
        userDao.delete(id);
    }

    public User login(UserLoginDTO dto) {
        User user = userDao.findByEmail(dto.getEmail());
        if (user == null) {
            throw new IllegalArgumentException("Пользователь не найден");
        }

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Неверный пароль");
        }

        return user;
    }

    private UserDTO mapToDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                user.getName(),
                user.getAvatarPath()
        );
    }
}
