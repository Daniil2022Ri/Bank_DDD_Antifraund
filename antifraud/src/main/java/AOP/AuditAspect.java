package AOP;

import config.ApplicationConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AuditAspect {

    @AfterReturning(pointcut = ApplicationConstant.POINTCUT_CREATE, returning = "result")
    public void logCreateOperation(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String entityType = methodName.replace("create", "");
            log.info(ApplicationConstant.MSG_CREATED, entityType, methodName, extractSuspiciousDetails(result));
        } catch (Exception e) {
            log.error(ApplicationConstant.MSG_ERR_ASPECT_CREATE, joinPoint.getSignature().getName(), e);
        }
    }

    @AfterReturning(pointcut = ApplicationConstant.POINTCUT_UPDATE, returning = "result")
    public void logUpdateOperation(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String entityType = methodName.replace("update", "");
            Long id = extractId(result);
            log.warn(ApplicationConstant.MSG_UPDATED, entityType, id, extractSuspiciousDetails(result));
        } catch (Exception e) {
            log.error(ApplicationConstant.MSG_ERR_ASPECT_UPDATE, joinPoint.getSignature().getName(), e);
        }
    }

    @Before(ApplicationConstant.POINTCUT_DELETE)
    public void logDeleteOperation(JoinPoint joinPoint) {
        try {
            Object[] args = joinPoint.getArgs();
            Long id = (args.length > 0) ? (Long) args[0] : null;
            String type = (args.length > 1) ? (String) args[1] : "Unknown";
            log.info(ApplicationConstant.MSG_DELETED, type, id);
        } catch (Exception e) {
            log.error(ApplicationConstant.MSG_ERR_ASPECT_DELETE, joinPoint.getSignature().getName(), e);
        }
    }

    @AfterThrowing(pointcut = ApplicationConstant.POINTCUT_SERVICE, throwing = "ex")
    public void logExceptions(JoinPoint joinPoint, Exception ex) {
        try {
            String methodName = joinPoint.getSignature().getName();
            log.error(ApplicationConstant.MSG_ERR_SERVICE, methodName, ex.getMessage());
        } catch (Exception e) {
            log.error("Критическая ошибка в аспекте логирования исключений", e);
        }
    }

    @AfterReturning(pointcut = ApplicationConstant.POINTCUT_GET_BY_ID, returning = "result")
    public void logGetByIdOperations(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            Object[] args = joinPoint.getArgs();
            Long id = (args.length > 0) ? (Long) args[0] : null;
            String entityType = methodName.replace("get", "").replace("ById", "");
            log.debug(ApplicationConstant.MSG_RECEIVED, entityType, id);
        } catch (Exception e) {
            log.error(ApplicationConstant.MSG_ERR_ASPECT_GET, joinPoint.getSignature().getName(), e);
        }
    }
    private Long extractId(Object dto) {
        if (dto == null) return null;
        try {
            Method getIdMethod = dto.getClass().getMethod("getId");
            return (Long) getIdMethod.invoke(dto);
        } catch (Exception e) {
            return null;
        }
    }
    private String extractSuspiciousDetails(Object dto) {
        if (dto == null) return "нет данных";
        try {
            Class<?> dtoClass = dto.getClass();
            Boolean isBlocked = (Boolean) invokeSafe(dtoClass, dto, "isBlocked");
            Boolean isSuspicious = (Boolean) invokeSafe(dtoClass, dto, "isSuspicious");
            String blockedReason = (String) invokeSafe(dtoClass, dto, "getBlockedReason");
            String suspiciousReason = (String) invokeSafe(dtoClass, dto, "getSuspiciousReason");
            return String.format("Заблокирована='%s', Подозрительна=%s, Причина='%s'/'%s'",
                    isBlocked, isSuspicious, blockedReason, suspiciousReason);
        } catch (Exception e) {
            return "Ошибка извлечения деталей: " + e.getMessage();
        }
    }

    private Object invokeSafe(Class<?> clazz, Object obj, String methodName) {
        try {
            return clazz.getMethod(methodName).invoke(obj);
        } catch (Exception e) {
            return null;
        }
    }
}