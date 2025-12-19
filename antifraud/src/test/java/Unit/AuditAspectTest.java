package Unit;

import AOP.AuditAspect;
import dto.SuspiciousCardTransferDto;
import mappers.SuspiciousAccountTransferMapper;
import mappers.SuspiciousCardTransferMapper;
import mappers.SuspiciousPhoneTransferMapper;
import model.SuspiciousCardTransfer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import org.springframework.context.ApplicationContext;
import repository.SuspiciousAccountTransferRepository;
import repository.SuspiciousCardTransferRepository;
import repository.SuspiciousPhoneTransferRepository;
import service.AuditService;
import service.SuspiciousTransferService;
import service.SuspiciousTransferServiceImpl;

import java.lang.reflect.Field;
import java.util.Optional;

import static config.ApplicationConstant.NAME_AUDIT_SERVICE;
import static config.ApplicationConstant.VALUE_SYSTEM;
import static config.TestConstants.FAILED_INJECT_AUDIT_SERVICE;
import static config.TestConstants.ID_VALID;
import static config.TestConstants.CARD;
import static config.TestConstants.BLOCKED_TRUE;
import static config.TestConstants.SUSPICIOUS_TRUE;
import static config.TestConstants.REASON_BLOCKED;
import static config.TestConstants.REASON_SUSPICIOUS;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AuditAspectTest {

    @Mock
    private AuditService auditService;

    @Mock
    private SuspiciousCardTransferRepository cardRepo;
    @Mock
    private SuspiciousPhoneTransferRepository phoneRepo;
    @Mock
    private SuspiciousAccountTransferRepository accountRepo;
    @Mock
    private SuspiciousCardTransferMapper cardMapper;
    @Mock
    private SuspiciousPhoneTransferMapper phoneMapper;
    @Mock
    private SuspiciousAccountTransferMapper accountMapper;

    @Mock
    private ApplicationContext applicationContext;

    private AuditAspect auditAspect;
    private SuspiciousTransferService proxyService;

    @BeforeEach
    void setUp() {
        auditAspect = new AuditAspect();

        try {
            Field auditServiceField = AuditAspect.class.getDeclaredField(NAME_AUDIT_SERVICE);
            auditServiceField.setAccessible(true);
            auditServiceField.set(auditAspect, auditService);
        } catch (Exception e) {
            throw new RuntimeException(FAILED_INJECT_AUDIT_SERVICE, e);
        }

        SuspiciousTransferServiceImpl realService = new SuspiciousTransferServiceImpl(
                cardRepo, phoneRepo, accountRepo,
                cardMapper, phoneMapper, accountMapper
        );

        AspectJProxyFactory factory = new AspectJProxyFactory(realService);
        factory.setProxyTargetClass(true);
        factory.addAspect(auditAspect);
        proxyService = factory.getProxy();
    }

    @Test
    @DisplayName("Aspect: Log CREATE Operation for Card")
    void logCreate() {
        SuspiciousCardTransferDto dto = createCardDto();
        SuspiciousCardTransfer entity = createCardEntity();
        SuspiciousCardTransfer savedEntity = createCardEntity();
        savedEntity.setId(ID_VALID);

        when(cardMapper.toEntity(dto)).thenReturn(entity);
        when(cardRepo.save(entity)).thenReturn(savedEntity);
        when(cardMapper.toDto(savedEntity)).thenReturn(dto);

        proxyService.createCard(dto);

        verify(auditService).logCreate(
                eq(CARD),
                any(SuspiciousCardTransferDto.class),
                eq(VALUE_SYSTEM)
        );
    }

    @Test
    @DisplayName("Aspect: Log UPDATE Operation for Card")
    void logUpdateCardOperation() {
        SuspiciousCardTransferDto dto = createCardDto();
        SuspiciousCardTransfer entity = createCardEntity();

        when(cardRepo.findById(ID_VALID)).thenReturn(Optional.of(entity));
        when(cardRepo.save(entity)).thenReturn(entity);
        when(cardMapper.toDto(entity)).thenReturn(dto);

        proxyService.updateCard(ID_VALID, dto);

        verify(auditService).logUpdate(
                eq(CARD),
                any(),
                any(),
                eq(VALUE_SYSTEM)
        );
    }

    @Test
    @DisplayName("Aspect: Log GET_BY_ID Operation")
    void logGetByIdOperation() {
        SuspiciousCardTransfer entity = createCardEntity();
        SuspiciousCardTransferDto dto = createCardDto();

        when(cardRepo.findById(ID_VALID)).thenReturn(Optional.of(entity));
        when(cardMapper.toDto(entity)).thenReturn(dto);

        proxyService.getCardById(ID_VALID);

    }

    @Test
    @DisplayName("Aspect: Test captureOldEntity on update")
    void testCaptureOldEntity() {
        SuspiciousCardTransferDto dto = createCardDto();
        SuspiciousCardTransfer entity = createCardEntity();

        when(cardRepo.findById(ID_VALID)).thenReturn(Optional.of(entity));
        when(cardRepo.save(entity)).thenReturn(entity);
        when(cardMapper.toDto(entity)).thenReturn(dto);

        proxyService.updateCard(ID_VALID, dto);

        verify(auditService).logUpdate(
                eq(CARD),
                any(SuspiciousCardTransferDto.class),
                any(SuspiciousCardTransferDto.class),
                eq(VALUE_SYSTEM)
        );
    }

    @Test
    @DisplayName("Aspect: Log UPDATE with null old entity")
    void logUpdateWithNullOldEntity() {
        SuspiciousCardTransferDto dto = createCardDto();
        SuspiciousCardTransfer entity = createCardEntity();

        when(cardRepo.findById(ID_VALID)).thenReturn(Optional.of(entity));
        when(cardRepo.save(entity)).thenReturn(entity);
        when(cardMapper.toDto(entity)).thenReturn(dto);

        proxyService.updateCard(ID_VALID, dto);
        verify(auditService).logUpdate(
                eq(CARD),
                any(),
                any(SuspiciousCardTransferDto.class),
                eq(VALUE_SYSTEM)
        );
    }

    private SuspiciousCardTransferDto createCardDto() {
        return SuspiciousCardTransferDto.builder()
                .id(ID_VALID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(REASON_BLOCKED)
                .suspiciousReason(REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousCardTransfer createCardEntity() {
        return SuspiciousCardTransfer.builder()
                .id(ID_VALID)
                .blocked(BLOCKED_TRUE)
                .suspicious(SUSPICIOUS_TRUE)
                .blockedReason(REASON_BLOCKED)
                .suspiciousReason(REASON_SUSPICIOUS)
                .build();
    }

}