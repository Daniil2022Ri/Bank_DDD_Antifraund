package com.bank.authorization.services;


import com.bank.authorization.entities.Role;
import com.bank.authorization.entities.User;
import com.bank.authorization.exceptions.CustomValidException;
import com.bank.authorization.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;


@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserServiceImpl userService;


    @Test
    void getAllUsers_notEmpty() {
        List<User> expectedUsers = List.of(
                new User(1, 1111, "admin", Role.ROLE_ADMIN),
                new User(2, 2222, "user", Role.ROLE_USER)
        );
        doReturn(expectedUsers).when(userRepository).findAll();
        List<User> actualUsers = userService.getAllUsers();

        Assertions.assertThat(actualUsers).isEqualTo(expectedUsers);
        Assertions.assertThat(actualUsers).hasSize(2);
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void getAllUsers_empty() {
        doReturn(Collections.emptyList()).when(userRepository).findAll();
        List<User> actualUsers = userService.getAllUsers();

        Assertions.assertThat(actualUsers).isEqualTo(Collections.emptyList());
        Assertions.assertThat(actualUsers).isEmpty();
        verify(userRepository, times(1)).findAll();
    }


    @Test
    void getUserById_exist() {
        User expectedUser = new User(1, 1111, "admin", Role.ROLE_ADMIN);
        doReturn(Optional.of(expectedUser)).when(userRepository).findById(1L);

        User actualUser = userService.getUserById(1);

        Assertions.assertThat(actualUser).isEqualTo(expectedUser);
    }

    @Test
    void getUserById_notExist() {
        doReturn(Optional.empty()).when(userRepository).findById(1L);
        Assertions.assertThatThrownBy(() -> userService.getUserById(1))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Пользователь с id 1 не найден");
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void update_newProfileIdNotExist() {
        User updatedUser = new User(333, "admin", Role.ROLE_ADMIN);
        long id = 1;
        User expectedUser = new User(1, 333, "adminEncodePassword", Role.ROLE_ADMIN);
        User existUser = new User(1, 111, "oldEncodePassword", Role.ROLE_USER);

        doReturn(Optional.of(existUser)).when(userRepository).findById(id);
        doReturn(Optional.empty()).when(userRepository).findByProfileId(anyLong());
        doReturn("adminEncodePassword").when(passwordEncoder).encode(anyString());
        doReturn(expectedUser).when(userRepository).save(any(User.class));

        User actualUser = userService.update(updatedUser, 1);

        Assertions.assertThat(actualUser).isEqualTo(expectedUser);
        verify(passwordEncoder).encode("admin");
        verify(userRepository).findByProfileId(updatedUser.getProfileId());
        verify(userRepository).save(updatedUser);

    }

    @Test
    void update_newProfileIdExistAnotherUser() {
        User updatedUser = new User(333, "admin", Role.ROLE_ADMIN);
        long id = 1;
        doReturn(Optional.of(new User(1, 111, "oldPasswordEncode", Role.ROLE_ADMIN)))
                .when(userRepository).findById(id);
        doReturn(Optional.of(new User(3, 333, "oldPasswordEncode", Role.ROLE_USER)))
                .when(userRepository).findByProfileId(updatedUser.getProfileId());

        Assertions.assertThatThrownBy(() -> userService.update(updatedUser, 1))
                .isInstanceOf(CustomValidException.class)
                .hasMessage("Profile id 333 занят");
        verifyNoInteractions(passwordEncoder);
    }

    @Test
    void update_oldProfileId() {
        User updatedUser = new User(
                333, "admin", Role.ROLE_ADMIN);
        long id = 1;
        User existUser = new User(
                1, 333, "oldEncodePassword", Role.ROLE_USER);
        User expectedUser = new User(
                1, 333, "adminEncodePassword", Role.ROLE_ADMIN);

        doReturn(Optional.of(existUser)).when(userRepository).findById(id);
        doReturn(Optional.of(existUser)).when(userRepository)
                .findByProfileId(updatedUser.getProfileId());
        doReturn("adminEncodePassword")
                .when(passwordEncoder).encode(updatedUser.getPassword());
        doReturn(expectedUser).when(userRepository).save(any(User.class));

        User actualUser = userService.update(updatedUser, 1);

        Assertions.assertThat(actualUser).isEqualTo(expectedUser);
        verify(passwordEncoder).encode("admin");
        verify(userRepository).save(updatedUser);

    }

    @Test
    void update_notExistUser() {
        User updatedUser = new User(333, "admin", Role.ROLE_ADMIN);
        long id = 1;
        doReturn(Optional.empty()).when(userRepository).findById(id);
        Assertions.assertThatThrownBy(() -> userService.update(updatedUser, id)).isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Пользователь с id 1 не найден");
        verifyNoInteractions(passwordEncoder);
    }


    @Test
    void delete_notExistUser() {
        long id = 1;

        doReturn(Optional.empty()).when(userRepository).findById(id);

        Assertions.assertThatThrownBy(() -> userService.delete(id)).isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Пользователь с id 1 не найден");
        verify(userRepository, never()).delete(any());
    }

    @Test
    void delete_existUser() {
        long id = 1;
        User existUser = new User(1, 111, "oldPasswordEncode", Role.ROLE_USER);

        doReturn(Optional.of(existUser)).when(userRepository).findById(id);

        userService.delete(id);
        verify(userRepository).delete(existUser);
    }


    @Test
    void createNewUser_notExistUser() {
        User newUser = new User(111, "password", Role.ROLE_USER);

        doReturn(Optional.empty()).when(userRepository).findByProfileId(newUser.getProfileId());
        doReturn("encodePassword").when(passwordEncoder).encode(newUser.getPassword());

        userService.createNewUser(newUser);

        verify(passwordEncoder).encode("password");
        verify(userRepository).save(newUser);
        verify(userRepository).save(argThat(user -> "encodePassword".equals(user.getPassword())));
    }

    @Test
    void createNewUser_existUser() {
        User newUser = new User(111, "password", Role.ROLE_USER);
        User exixtUser = new User(1, 111, "encodePassword", Role.ROLE_ADMIN);

        doReturn(Optional.of(exixtUser)).when(userRepository).findByProfileId(newUser.getProfileId());

        Assertions.assertThatThrownBy(() -> userService.createNewUser(newUser)).isInstanceOf(CustomValidException.class)
                .hasMessage("Пользователь 111 уже существует");
        verify(userRepository, never()).save(any());
        verifyNoInteractions(passwordEncoder);
    }
}