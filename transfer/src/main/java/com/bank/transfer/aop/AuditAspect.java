package com.bank.transfer.aop;

import com.bank.transfer.audit.Auditable;
import com.bank.transfer.entities.Audit;
import com.bank.transfer.repositories.AuditRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.OffsetDateTime;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditAspect {
    private final KafkaTemplate<String, Audit> auditKafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${app.audit.user-header:X-User}")
    private String userHeader;

    @Value("${app.audit.default-principal:anonymous}")
    private String defaultPrincipal;

    @Value("${app.audit.serialization-error-message:{\\\"error\\\":\\\"serialization_failed\\\"}}")
    private String serializationErrorMessage;

    @Value("${app.kafka.topics.audit:audit-topic}")
    private String auditTopic;

    public enum OperationStatus {
        SUCCESS(":SUCCESS"),
        ERROR(":ERROR");

        private final String suffix;

        OperationStatus(String suffix) {
            this.suffix = suffix;
        }

        public String getSuffix() {
            return suffix;
        }
    }

    @Around("@annotation(com.bank.transfer.audit.Auditable) || within(@com.bank.transfer.audit.Auditable *)")
    public Object aroundAuditable(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        Auditable auditable = method.getAnnotation(Auditable.class);
        if (auditable == null) {
            auditable = method.getDeclaringClass().getAnnotation(Auditable.class);
        }

        String entityType = resolveEntityType(auditable, method);
        String operation = resolveOperation(auditable, method);
        String principal = getPrincipalName();

        Object result = null;
        Throwable thrown = null;
        OffsetDateTime now = OffsetDateTime.now();

        Object before = getTargetEntity(joinPoint, auditable);

        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable t) {
            thrown = t;
            throw t;
        } finally {
            try {
                OperationStatus status = thrown != null ? OperationStatus.ERROR : OperationStatus.SUCCESS;

                Audit audit = Audit.builder()
                        .entityType(entityType)
                        .operationType(operation + status.getSuffix())
                        .createdBy(principal)
                        .createdAt(now)
                        .entityJson(serialize(before))
                        .newEntityJson(serialize(result))
                        .build();
                auditKafkaTemplate.send(auditTopic, audit);
            } catch (Exception exception) {
                log.error("Failed to write audit record", exception);
            }
        }
    }

    private String resolveEntityType(Auditable auditable, Method method) {
        if (auditable != null && !auditable.entityType().isBlank()) {
            return auditable.entityType();
        }
        return method.getDeclaringClass().getSimpleName();
    }

    private String resolveOperation(Auditable auditable, Method method) {
        if (auditable != null && !auditable.operation().isBlank()) {
            return auditable.operation();
        }

        return method.getName();
    }

    private Object getTargetEntity(ProceedingJoinPoint joinPoint, Auditable auditable) {
        if (auditable != null && auditable.entityParameterIndex() >= 0) {
            int index = auditable.entityParameterIndex();
            if (index < joinPoint.getArgs().length) {
                return joinPoint.getArgs()[index];
            }
        }

        return joinPoint.getArgs().length > 0 ? joinPoint.getArgs()[0] : null;
    }

    private String serialize(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException jsonProcessingException) {
            log.warn("Failed to serialize object for audit: {}", jsonProcessingException.getMessage());
            return serializationErrorMessage;
        }
    }

    private String getPrincipalName() {
        try {
            ServletRequestAttributes servletRequestAttributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (servletRequestAttributes != null) {
                HttpServletRequest request = servletRequestAttributes.getRequest();
                String userHeaderValue = request.getHeader(userHeader);
                if (userHeaderValue != null && !userHeaderValue.isBlank()) {
                    return userHeaderValue;
                }
            }
        } catch (Exception exception) {
            log.warn("Failed to get principal from request headers: {}", exception.getMessage());
        }
        return defaultPrincipal;
    }
}

