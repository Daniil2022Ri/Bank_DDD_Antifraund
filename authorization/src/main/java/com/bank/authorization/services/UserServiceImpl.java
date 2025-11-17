package com.bank.authorization.services;

import com.bank.authorization.entities.User;
import com.bank.authorization.exceptions.CustomValidException;
import com.bank.authorization.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(long id) {
        return userRepository.findById(id).orElseThrow(() -> {
            log.error("Пользователь с id {} не найден", id);
            return new EntityNotFoundException(
                    String.format("Пользователь с id %d не найден", id));
        });
    }

    @Transactional
    @Override
    public User update(User updatedUser, long id) {
        User existUser = getUserById(id);
        if (newProfileIdForUpdate(id, updatedUser)) {
            updatedUser.setId(existUser.getId());
            if (!updatedUser.getPassword().equals(existUser.getPassword())) {
                updatedUser.setPassword(
                        passwordEncoder.encode(
                                updatedUser.getPassword()
                        )
                );
            }
            User user = userRepository.save(updatedUser);
            log.info("Пользователь с id {} обновлен", id);
            return user;
        } else {
            log.error("Profile id {} уже занят", updatedUser.getProfileId());
            throw new CustomValidException(String.format("Profile id %d занят", updatedUser.getProfileId()));
        }

    }

    @Transactional
    @Override
    public void delete(long id) {
        userRepository.delete(getUserById(id));
        log.info("Пользователь с id {} удален", id);
    }

    @Transactional
    @Override
    public void createNewUser(User user) {
        if (existUserForCreate(user.getProfileId())) {
            log.error("Попытка создания существующего пользователя");
            throw new CustomValidException(String.format("Пользователь %d уже существует", user.getProfileId()));
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        log.info("Пользователь {} успешно создан", user.getProfileId());
    }

    private boolean existUserForCreate(long profileId) {
        return userRepository.findByProfileId(profileId).isPresent();
    }

    private boolean newProfileIdForUpdate(long id, User updatedUser) {
        Optional<User> user = userRepository.findByProfileId(updatedUser.getProfileId());
        return user.isEmpty() || user.get().getId() == id;
    }
}
