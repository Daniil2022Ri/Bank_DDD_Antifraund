package com.bank.authorization.services;

import com.bank.authorization.dtos.user.UserDto;
import com.bank.authorization.entities.Role;
import com.bank.authorization.entities.User;
import com.bank.authorization.mappers.UserMapper;
import com.bank.authorization.repositories.AuditRepository;
import com.bank.authorization.services.AuditServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
class AuditServiceImplTest {
    private final String AUTHORIZATION = "AUTHORIZATION";
    private final String CREATE_EVENT = "CREATE";
    private final String UPDATE_EVENT = "UPDATE";
    @Mock
    private AuditRepository auditRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private AuditServiceImpl auditService;


    @Test
    void addCreate_SYSTEM() throws JsonProcessingException {
        User userToCreate = new User(1, 111, "password", Role.ROLE_ADMIN);
        UserDto userDtoToCreate = new UserDto(
                userToCreate.getProfileId(),
                userToCreate.getPassword(),
                userToCreate.getRole().name());
        String json = """ 
                {
                     "profile": 111,
                     "password": "password",
                     "role": "ROLE_ADMIN"
                }
                """;

        doReturn(userDtoToCreate).when(userMapper).toDto(any(User.class));
        doReturn(json).when(objectMapper).writeValueAsString(any(UserDto.class));

        auditService.addCreate(userToCreate);

        verify(auditRepository).save(argThat(audit ->
                audit.getEntityType().equals(userToCreate.getClass().getSimpleName()) &&
                        audit.getOperationType().equals(CREATE_EVENT) &&
                        audit.getCreatedBy().equals(AUTHORIZATION) &&
                        audit.getNewEntityJson() == null &&
                        audit.getEntityJson().equals(json)
        ));
        verify(userMapper).toDto(userToCreate);
        verify(objectMapper).writeValueAsString(userDtoToCreate);
    }

    @Test
    void addCreate_authUser() throws JsonProcessingException {
        User userToCreate = new User(1, 111, "password", Role.ROLE_ADMIN);
        UserDto userDtoToCreate = new UserDto(
                userToCreate.getProfileId(),
                userToCreate.getPassword(),
                userToCreate.getRole().name());
        String json = """
                {
                    "profile": 111,
                    "password": "password",
                    "role": "ROLE_ADMIN"
                }
                """;
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "testUser",
                "testPassword",
                Collections.singleton(new SimpleGrantedAuthority("ROLE_ADMIN"))
        ));

        doReturn(userDtoToCreate).when(userMapper).toDto(any(User.class));
        doReturn(json).when(objectMapper).writeValueAsString(any(UserDto.class));

        auditService.addCreate(userToCreate);

        verify(auditRepository).save(argThat(audit ->
                audit.getEntityType().equals(userToCreate.getClass().getSimpleName()) &&
                        audit.getOperationType().equals(CREATE_EVENT) &&
                        audit.getCreatedBy().equals("testUser") &&
                        audit.getNewEntityJson() == null &&
                        audit.getEntityJson().equals(json)
        ));
        verify(userMapper).toDto(userToCreate);
        verify(objectMapper).writeValueAsString(userDtoToCreate);

        SecurityContextHolder.clearContext();
    }

    @Test
    void addUpdate_authUser() throws JsonProcessingException {
        User existUser = new User(1, 111, "password", Role.ROLE_USER);
        User userToUpdate = new User(222, "password", Role.ROLE_ADMIN);
        UserDto userDtoToUpdate = new UserDto(
                userToUpdate.getProfileId(),
                userToUpdate.getPassword(),
                userToUpdate.getRole().name()
        );
        UserDto existUserDto = new UserDto(
                existUser.getProfileId(),
                existUser.getPassword(),
                existUser.getRole().name()
        );
        String newJson = """
                {
                    "profile": 222,
                    "password": "password",
                    "role": "ROLE_ADMIN"
                }
                """;

        String oldJson = """
                {
                    "profile": 111,
                    "password": "password",
                    "role": "ROLE_USER"
                }
                """;
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "testUser",
                "testPassword",
                Collections.singleton(new SimpleGrantedAuthority("ROLE_ADMIN"))
        ));

        doReturn(existUserDto).when(userMapper).toDto(existUser);
        doReturn(userDtoToUpdate).when(userMapper).toDto(userToUpdate);
        doReturn(oldJson).when(objectMapper).writeValueAsString(existUserDto);
        doReturn(newJson).when(objectMapper).writeValueAsString(userDtoToUpdate);


        auditService.addUpdate(existUser, userToUpdate);


        verify(auditRepository).save(argThat(audit ->
                audit.getEntityType().equals(userToUpdate.getClass().getSimpleName()) &&
                        audit.getOperationType().equals(UPDATE_EVENT) &&
                        audit.getCreatedBy().equals("testUser") &&
                        audit.getNewEntityJson().equals(newJson) &&
                        audit.getEntityJson().equals(oldJson)
        ));
        SecurityContextHolder.clearContext();
    }

    @Test
    void addUpdate_SYSTEM() throws JsonProcessingException {
        User existUser = new User(1, 111, "password", Role.ROLE_USER);
        User userToUpdate = new User(222, "password", Role.ROLE_ADMIN);
        UserDto userDtoToUpdate = new UserDto(
                userToUpdate.getProfileId(),
                userToUpdate.getPassword(),
                userToUpdate.getRole().name()
        );
        UserDto existUserDto = new UserDto(
                existUser.getProfileId(),
                existUser.getPassword(),
                existUser.getRole().name()
        );
        String newJson = """
                {
                    "profile": 222,
                    "password": "password",
                    "role": "ROLE_ADMIN"
                }
                """;

        String oldJson = """
                {
                    "profile": 111,
                    "password": "password",
                    "role": "ROLE_USER"
                }
                """;

        doReturn(existUserDto).when(userMapper).toDto(existUser);
        doReturn(userDtoToUpdate).when(userMapper).toDto(userToUpdate);
        doReturn(oldJson).when(objectMapper).writeValueAsString(existUserDto);
        doReturn(newJson).when(objectMapper).writeValueAsString(userDtoToUpdate);


        auditService.addUpdate(existUser, userToUpdate);


        verify(auditRepository).save(argThat(audit ->
                audit.getEntityType().equals(userToUpdate.getClass().getSimpleName()) &&
                        audit.getOperationType().equals(UPDATE_EVENT) &&
                        audit.getCreatedBy().equals(AUTHORIZATION) &&
                        audit.getNewEntityJson().equals(newJson) &&
                        audit.getEntityJson().equals(oldJson)
        ));
    }


}