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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;


import java.lang.reflect.Method;
import java.time.OffsetDateTime;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditAspect {
    private final AuditRepository auditRepository;
    private final ObjectMapper objectMapper;

    @Around("@annotation(com.bank.transfer.audit.Auditable) || within(@com.bank.transfer.audit.Auditable *)")
    public Object aroundAuditable(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Auditable auditable = method.getAnnotation(Auditable.class);
        if (auditable == null) {
            auditable = method.getDeclaringClass().getAnnotation(Auditable.class);
        }


        String entityType = auditable != null && !auditable.entityType().isEmpty() ? auditable.entityType() : method.getName();
        String operation = auditable != null && !auditable.operation().isEmpty() ? auditable.operation() : "UNKNOWN";


        String principal = getPrincipalName();
        Object before = null; // For create operations we usually don't have before state
        Object result = null;
        Throwable thrown = null;
        OffsetDateTime now = OffsetDateTime.now();


        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable t) {
            thrown = t;
            throw t;
        } finally {
            try {
                Audit audit = Audit.builder()
                        .entityType(entityType)
                        .operationType(operation + (thrown != null ? ":ERROR" : ":OK"))
                        .createdBy(principal)
                        .createdAt(now)
                        .entityJson(serialize(before == null ? result : before))
                        .newEntityJson(serialize(result))
                        .build();
                auditRepository.save(audit);
            } catch (Exception ex) {
                log.error("Failed to write audit record", ex);
            }
        }
    }


    private String serialize(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize object for audit: {}", e.getMessage());
            return "{\"error\":\"serialization_failed\"}";
        }
    }


    private String getPrincipalName() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return "anonymous";
        Object principal = auth.getPrincipal();
        if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
            return ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
        }
        return String.valueOf(auth.getName());
    }

}
