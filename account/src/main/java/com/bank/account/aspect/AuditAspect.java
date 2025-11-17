package com.bank.account.aspect;

import com.bank.account.dto.AuditDto;
import com.bank.account.entity.AccountEntity;
import com.bank.account.service.AuditService;
import com.bank.account.util.JsonUtil;
import com.bank.account.util.OperationType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

//Аспект для автоматического аудита изменений учетных записей
//Перехватывает операции создания и обновления для логирования в аудит
@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditService auditService;
    private static final String ENTITY_TYPE = "ACCOUNT";

    //Перехватывает успешное выполнение методов create и update в AccountServiceImpl
    @AfterReturning(
            pointcut = "execution(* com.bank.account.service.AccountServiceImpl.create(..)) || " +
                    "execution(* com.bank.account.service.AccountServiceImpl.update(..))",
            returning = "result"
    )
    public void logAccountChanges(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String currentUser = getCurrentUser();
            OperationType operationType = methodName.equals("create") ?
                    OperationType.CREATE : OperationType.UPDATE;

            if (result instanceof AccountEntity account) {
                AuditDto auditDto = buildAuditDto(account, operationType, currentUser);
                auditService.save(auditDto);

                log.info("Audit logged for {} operation on account ID: {}",
                        operationType.getValue(), account.getId());
            }
        } catch (Exception e) {
            log.error("Error while logging audit: {}", e.getMessage(), e);
        }
    }

    //Создает DTO для записи аудита
    private AuditDto buildAuditDto(AccountEntity account, OperationType operationType, String currentUser) {
        return AuditDto.builder()
                .entityType(ENTITY_TYPE)
                .operationType(operationType.getValue())
                .createdBy(currentUser)
                .modifiedBy(operationType == OperationType.UPDATE ? currentUser : null)
                .createdAt(LocalDateTime.now())
                .modifiedAt(operationType == OperationType.UPDATE ? LocalDateTime.now() : null)
                .entityJson(JsonUtil.toJson(account))
                .newEntityJson(operationType == OperationType.UPDATE ? JsonUtil.toJson(account) : null)
                .build();
    }

    //Получает имя текущего пользователя
    private String getCurrentUser() {
        return "system";
    }
}