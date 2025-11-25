package com.bank.authorization.consumers;

import com.bank.authorization.consumers.ConsumerService;
import com.bank.authorization.dtos.events.UserCreatedEvent;
import com.bank.authorization.dtos.events.UserDeleteEvent;
import com.bank.authorization.dtos.events.UserEvent;
import com.bank.authorization.dtos.events.UserGetEvent;
import com.bank.authorization.dtos.events.UserGetResponse;
import com.bank.authorization.dtos.events.UserUpdateEvent;
import com.bank.authorization.dtos.user.UserDto;
import com.bank.authorization.dtos.user.UserDtoForUpdate;
import com.bank.authorization.entities.Role;
import com.bank.authorization.entities.User;
import com.bank.authorization.exceptions.UnknownEventException;
import com.bank.authorization.mappers.UserMapper;
import com.bank.authorization.services.UserService;
import com.bank.authorization.utils.EventType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ConsumerServiceTest {
    private final String STATUS_OK = "OK";

    @Mock
    private UserMapper userMapper;
    @Mock
    private UserService userService;
    @InjectMocks
    private ConsumerService consumerService;

    @Test
    void create() {
        User user = new User(111L, "password", Role.ROLE_ADMIN);
        UserCreatedEvent createdEvent = new UserCreatedEvent(
                new UserDto(user.getProfileId(), user.getPassword(), user.getRole().name())
        );

        doReturn(user).when(userMapper).toEntity(any(UserDto.class));

        consumerService.create(createdEvent);

        verify(userService).createNewUser(user);
        verify(userMapper).toEntity(argThat(userDto ->
                userDto.getProfile() == user.getProfileId() &&
                        userDto.getPassword().equals(user.getPassword()) &&
                        userDto.getRole().equals(user.getRole().name())));
        assertThat(createdEvent.getAction()).isEqualTo(EventType.CREAT);
    }

    @Test
    void update() {
        User user = new User(111L, "password", Role.ROLE_ADMIN);
        UserUpdateEvent updateEvent = new UserUpdateEvent(
                new UserDtoForUpdate(user.getProfileId(), user.getPassword(), user.getRole().name()),
                1
        );
        doReturn(user).when(userMapper).toEntityForUpdate(any(UserDtoForUpdate.class));

        consumerService.update(updateEvent);

        verify(userService).update(user, updateEvent.getUserIdForUpdate());
        verify(userMapper).toEntityForUpdate(argThat(userDto ->
                userDto.getProfile() == user.getProfileId() &&
                        userDto.getPassword().equals(user.getPassword()) &&
                        userDto.getRole().equals(user.getRole().name())));
        assertThat(updateEvent.getAction()).isEqualTo(EventType.UPDATE);
    }

    @Test
    void delete() {
        UserDeleteEvent deleteEvent = new UserDeleteEvent(1);


        consumerService.delete(deleteEvent);

        verify(userService).delete(deleteEvent.getUserIdForDelete());
        assertThat(deleteEvent.getAction()).isEqualTo(EventType.DELETE);
    }

    @Test
    void get_all() {
        User user1 = new User(1, 111, "password", Role.ROLE_USER);
        User user2 = new User(2, 222, "password", Role.ROLE_USER);
        UserDto userDto1 = new UserDto(user1.getProfileId(), user1.getPassword(), user1.getRole().name());
        UserDto userDto2 = new UserDto(user2.getProfileId(), user2.getPassword(), user2.getRole().name());
        List<User> expectedUSers = List.of(user1, user2);

        doReturn(expectedUSers).when(userService).getAllUsers();
        doReturn(userDto1).when(userMapper).toDto(user1);
        doReturn(userDto2).when(userMapper).toDto(user2);

        UserGetResponse response = consumerService.get(new UserGetEvent());

        verify(userService, never()).getUserById(anyLong());
        assertThat(response.getData()).hasSize(2);
        assertThat(response.getStatus()).isEqualTo(STATUS_OK);
        assertThat(response.getData()).isEqualTo(List.of(userDto1, userDto2));
    }

    @Test
    void get_byId() {
        User user = new User(1, 111, "password", Role.ROLE_USER);
        UserDto userDto = new UserDto(user.getProfileId(), user.getPassword(), user.getRole().name());

        doReturn(user).when(userService).getUserById(anyLong());
        doReturn(userDto).when(userMapper).toDto(any(User.class));


        UserGetResponse response = consumerService.get(new UserGetEvent(1L));

        verify(userService).getUserById(user.getId());
        verify(userMapper).toDto(user);
        verify(userService, never()).getAllUsers();
        assertThat(response.getData()).hasSize(1);
        assertThat(response.getStatus()).isEqualTo(STATUS_OK);
        assertThat(response.getData()).isEqualTo(List.of(userDto));
    }

    @ParameterizedTest
    @MethodSource("setArg")
    void unknowEvent(UserEvent userEvent) {
        userEvent.setAction(EventType.UNKNOWN);
        switch (userEvent.getAction()) {
            case CREAT:
                assertThatThrownBy(() ->
                        consumerService.create((UserCreatedEvent) userEvent))
                        .isInstanceOf(UnknownEventException.class).hasMessage("Неизвестнное событие");
                break;
            case UPDATE:
                assertThatThrownBy(() ->
                        consumerService.update((UserUpdateEvent) userEvent))
                        .isInstanceOf(UnknownEventException.class).hasMessage("Неизвестнное событие");
                break;
            case DELETE:
                assertThatThrownBy(() ->
                        consumerService.delete((UserDeleteEvent) userEvent))
                        .isInstanceOf(UnknownEventException.class).hasMessage("Неизвестнное событие");
                break;
            case GET_ALL:
                assertThatThrownBy(() ->
                        consumerService.get((UserGetEvent) userEvent))
                        .isInstanceOf(UnknownEventException.class).hasMessage("Неизвестнное событие");
                break;
        }
    }

    static Stream<Arguments> setArg() {
        return Stream.of(
                Arguments.of(new UserCreatedEvent(new UserDto(111L, "pass", Role.ROLE_USER.name()))),
                Arguments.of(new UserUpdateEvent(new UserDtoForUpdate(111L, "pass", Role.ROLE_USER.name()), 1)),
                Arguments.of(new UserDeleteEvent(1)),
                Arguments.of(new UserGetEvent())
        );
    }


}