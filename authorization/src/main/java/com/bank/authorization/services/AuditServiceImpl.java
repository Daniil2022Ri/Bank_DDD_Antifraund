package com.bank.authorization.services;

import com.bank.authorization.entities.Audit;
import com.bank.authorization.entities.User;
import com.bank.authorization.mappers.UserMapper;
import com.bank.authorization.repositories.AuditRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditServiceImpl implements AuditService {
    private final AuditRepository auditRepository;
    private final UserMapper userMapper;
    private final ObjectMapper objectMapper;

    private final String AUTHORIZATION = "AUTHORIZATION";
    private final String CREATE_EVENT = "CREATE";
    private final String UPDATE_EVENT = "UPDATE";

    @Transactional
    public void addCreate(User user) {
        try {
            String createdBy = getCurrentUser();
            String entityJson = objectMapper.writeValueAsString(userMapper.toDto(user));
            auditRepository.save(new Audit(
                    user.getClass().getSimpleName(),
                    CREATE_EVENT,
                    createdBy,
                    LocalDateTime.now(),
                    entityJson
            ));
            log.info("Аудит создания пользователя выполнен");
        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации пользователя в аудит", e);
        }

    }

    @Transactional
    public void addUpdate(User oldUser, User newUser) {
        try {
            String createdBy = getCurrentUser();
            String oldEntityJson = objectMapper.writeValueAsString(userMapper.toDto(oldUser));
            String entityJson = objectMapper.writeValueAsString(userMapper.toDto(newUser));
            auditRepository.save(new Audit(
                    newUser.getClass().getSimpleName(),
                    UPDATE_EVENT,
                    createdBy,
                    LocalDateTime.now(),
                    entityJson,
                    oldEntityJson
            ));
            log.info("Аудит обновления пользователя выполнен");
        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации пользователя в аудит", e);
        }

    }

    private String getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication == null ? AUTHORIZATION : authentication.getName();
    }

}
