package com.bank.authorization.services;

import com.bank.authorization.entities.Audit;
import com.bank.authorization.entities.User;
import com.bank.authorization.mappers.UserMapper;
import com.bank.authorization.repositories.AuditRepository;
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

    @Transactional
    public void addCreate(User user) {
        String createdBy = "SYSTEM";
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            createdBy = authentication.getName();
        }
        auditRepository.save(new Audit(
                user.getClass().getSimpleName(),
                "CREATE",
                createdBy,
                LocalDateTime.now(),
                userMapper.toDto(user)
        ));
        log.info("Аудит создания пользователя выполнен");
    }

    @Transactional
    public void addUpdate(User oldUser, User newUser) {
        String createdBy = "SYSTEM";
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            createdBy = authentication.getName();
        }
        auditRepository.save(new Audit(
                newUser.getClass().getSimpleName(),
                "UPDATE",
                createdBy,
                LocalDateTime.now(),
                userMapper.toDto(oldUser),
                userMapper.toDto(newUser)
        ));
        log.info("Аудит обновления пользователя выполнен");
    }

}
