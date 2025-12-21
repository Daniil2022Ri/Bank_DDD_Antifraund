package Unit;

import config.TestConstants;
import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import jakarta.persistence.EntityNotFoundException;
import mappers.SuspiciousAccountTransferMapper;
import mappers.SuspiciousCardTransferMapper;
import mappers.SuspiciousPhoneTransferMapper;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.SuspiciousAccountTransferRepository;
import repository.SuspiciousCardTransferRepository;
import repository.SuspiciousPhoneTransferRepository;
import service.SuspiciousTransferServiceImpl;

import java.util.List;
import java.util.Optional;

import static config.ApplicationConstant.ERR_CARD_NOT_FOUND;
import static config.ApplicationConstant.TYPE_CARD;
import static config.ApplicationConstant.ERR_PHONE_NOT_FOUND;
import static config.ApplicationConstant.ERR_INVALID_TYPE;
import static config.ApplicationConstant.ERR_ACCOUNT_NOT_FOUND;
import static config.ApplicationConstant.TYPE_PHONE;
import static config.ApplicationConstant.TYPE_ACCOUNT;
import static config.TestConstants.ID_NOT_FOUND;
import static config.TestConstants.ID_VALID;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;


@ExtendWith(MockitoExtension.class)
class SuspiciousTransferServiceImplTest {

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

    @InjectMocks
    private SuspiciousTransferServiceImpl service;

    @Test
    @DisplayName("Создание карты: Успех")
    void createCard_Success() {
        SuspiciousCardTransferDto dto = createCardDto();
        SuspiciousCardTransfer entity = createCardEntity();
        SuspiciousCardTransfer savedEntity = createCardEntity();
        savedEntity.setId(ID_VALID);

        when(cardMapper.toEntity(dto)).thenReturn(entity);
        when(cardRepo.save(entity)).thenReturn(savedEntity);
        when(cardMapper.toDto(savedEntity)).thenReturn(dto);

        SuspiciousCardTransferDto result = service.createCard(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        verify(cardRepo).save(entity);
        verify(cardMapper).toEntity(dto);
        verify(cardMapper).toDto(savedEntity);
    }

    @Test
    @DisplayName("Обновление карты: Успех")
    void updateCard_Success() {
        Long id = ID_VALID;
        SuspiciousCardTransferDto dto = createCardDto().toBuilder()
                .blocked(true)
                .suspicious(true)
                .blockedReason("Новая причина")
                .build();

        SuspiciousCardTransfer existingEntity = createCardEntity();
        SuspiciousCardTransfer updatedEntity = createCardEntity();
        updatedEntity.setBlocked(true);
        updatedEntity.setSuspicious(true);
        updatedEntity.setBlockedReason("Новая причина");

        when(cardRepo.findById(id)).thenReturn(Optional.of(existingEntity));
        when(cardRepo.save(existingEntity)).thenReturn(updatedEntity);
        when(cardMapper.toDto(updatedEntity)).thenReturn(dto);

        SuspiciousCardTransferDto result = service.updateCard(id, dto);

        assertNotNull(result);
        assertTrue(result.isBlocked());
        assertTrue(result.isSuspicious());
        assertEquals("Новая причина", result.getBlockedReason());

        verify(cardRepo).findById(id);
        verify(cardRepo).save(existingEntity);
        assertEquals(true, existingEntity.isBlocked());
        assertEquals(true, existingEntity.isSuspicious());
        assertEquals("Новая причина", existingEntity.getBlockedReason());
    }

    @Test
    @DisplayName("Обновление карты: ID не найден -> Исключение")
    void updateCard_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;
        SuspiciousCardTransferDto dto = createCardDto();

        when(cardRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.updateCard(id, dto)
        );

        assertTrue(exception.getMessage().contains(ERR_CARD_NOT_FOUND));
        verify(cardRepo, never()).save(any());
    }

    @Test
    @DisplayName("Удаление карты: Успех")
    void deleteCard_Success() {
        Long id = ID_VALID;

        service.deleteSuspiciousTransfer(id, TYPE_CARD);

        verify(cardRepo).deleteById(id);
    }

    @Test
    @DisplayName("Удаление с неверным типом: Исключение")
    void delete_InvalidType_ThrowsException() {
        Long id = ID_VALID;
        String invalidType = "invalid";

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.deleteSuspiciousTransfer(id, invalidType)
        );

        assertTrue(exception.getMessage().contains(ERR_INVALID_TYPE));
        verify(cardRepo, never()).deleteById(any());
    }

    @Test
    @DisplayName("Получение карты по ID: Успех")
    void getCardById_Success() {
        Long id = ID_VALID;
        SuspiciousCardTransfer entity = createCardEntity();
        SuspiciousCardTransferDto dto = createCardDto();

        when(cardRepo.findById(id)).thenReturn(Optional.of(entity));
        when(cardMapper.toDto(entity)).thenReturn(dto);

        SuspiciousCardTransferDto result = service.getCardById(id);

        assertNotNull(result);
        assertEquals(id, result.getId());
        verify(cardRepo).findById(id);
        verify(cardMapper).toDto(entity);
    }

    @Test
    @DisplayName("Получение карты по ID: Не найден -> Исключение")
    void getCardById_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;

        when(cardRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.getCardById(id)
        );

        assertTrue(exception.getMessage().contains(ERR_CARD_NOT_FOUND));
    }

    @Test
    @DisplayName("Получение всех карт: Успех")
    void getAllCards_Success() {
        List<SuspiciousCardTransfer> entities = List.of(createCardEntity());
        List<SuspiciousCardTransferDto> dtos = List.of(createCardDto());

        when(cardRepo.findAll()).thenReturn(entities);
        when(cardMapper.toDto(any(SuspiciousCardTransfer.class))).thenReturn(dtos.get(0));

        List<SuspiciousCardTransferDto> result = service.getAllCards();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(cardRepo).findAll();
        verify(cardMapper).toDto(entities.get(0));
    }

    @Test
    @DisplayName("Создание телефона: Успех")
    void createPhone_Success() {
        SuspiciousPhoneTransferDto dto = createPhoneDto();
        SuspiciousPhoneTransfer entity = createPhoneEntity();
        SuspiciousPhoneTransfer savedEntity = createPhoneEntity();
        savedEntity.setId(ID_VALID);

        when(phoneMapper.toEntity(dto)).thenReturn(entity);
        when(phoneRepo.save(entity)).thenReturn(savedEntity);
        when(phoneMapper.toDto(savedEntity)).thenReturn(dto);

        SuspiciousPhoneTransferDto result = service.createPhone(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        verify(phoneRepo).save(entity);
    }

    @Test
    @DisplayName("Создание аккаунта: Успех")
    void createAccount_Success() {
        SuspiciousAccountTransferDto dto = createAccountDto();
        SuspiciousAccountTransfer entity = createAccountEntity();
        SuspiciousAccountTransfer savedEntity = createAccountEntity();
        savedEntity.setId(ID_VALID);

        when(accountMapper.toEntity(dto)).thenReturn(entity);
        when(accountRepo.save(entity)).thenReturn(savedEntity);
        when(accountMapper.toDto(savedEntity)).thenReturn(dto);

        SuspiciousAccountTransferDto result = service.createAccount(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        verify(accountRepo).save(entity);
    }

    @Test
    @DisplayName("Обновление телефона: ID не найден -> Исключение")
    void updatePhone_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;
        SuspiciousPhoneTransferDto dto = createPhoneDto();

        when(phoneRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.updatePhone(id, dto)
        );

        assertTrue(exception.getMessage().contains(ERR_PHONE_NOT_FOUND));
        verify(phoneRepo, never()).save(any());
    }

    @Test
    @DisplayName("Обновление аккаунта: ID не найден -> Исключение")
    void updateAccount_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;
        SuspiciousAccountTransferDto dto = createAccountDto();

        when(accountRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.updateAccount(id, dto)
        );

        assertTrue(exception.getMessage().contains(ERR_ACCOUNT_NOT_FOUND));
        verify(accountRepo, never()).save(any());
    }

    @Test
    @DisplayName("Получение телефона по ID: Не найден -> Исключение")
    void getPhoneById_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;

        when(phoneRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.getPhoneById(id)
        );

        assertTrue(exception.getMessage().contains(ERR_PHONE_NOT_FOUND));
    }

    @Test
    @DisplayName("Получение аккаунта по ID: Не найден -> Исключение")
    void getAccountById_NotFound_ThrowsException() {
        Long id = ID_NOT_FOUND;

        when(accountRepo.findById(id)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> service.getAccountById(id)
        );

        assertTrue(exception.getMessage().contains(ERR_ACCOUNT_NOT_FOUND));
    }

    @Test
    @DisplayName("getAll с невалидным типом: Исключение")
    void getAll_InvalidType_ThrowsException() {
        String invalidType = "invalid";

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.getAll(invalidType)
        );

        assertTrue(exception.getMessage().contains(ERR_INVALID_TYPE));
    }

    @Test
    @DisplayName("getById с невалидным типом: Исключение")
    void getById_InvalidType_ThrowsException() {
        Long id = ID_VALID;
        String invalidType = "invalid";

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.getById(id, invalidType)
        );

        assertTrue(exception.getMessage().contains(ERR_INVALID_TYPE));
    }

    @Test
    @DisplayName("Удаление телефона: Успех")
    void deletePhone_Success() {
        Long id = ID_VALID;

        doNothing().when(phoneRepo).deleteById(id);

        service.deleteSuspiciousTransfer(id, TYPE_PHONE);

        verify(phoneRepo).deleteById(id);
    }

    @Test
    @DisplayName("Удаление аккаунта: Успех")
    void deleteAccount_Success() {
        Long id = ID_VALID;

        doNothing().when(accountRepo).deleteById(id);

        service.deleteSuspiciousTransfer(id, TYPE_ACCOUNT);

        verify(accountRepo).deleteById(id);
    }

    @Test
    @DisplayName("Обновление телефона: Успех")
    void updatePhone_Success() {
        Long id = ID_VALID;
        SuspiciousPhoneTransferDto dto = createPhoneDto().toBuilder()
                .blocked(true)
                .suspicious(true)
                .blockedReason("Новая причина телефона")
                .build();

        SuspiciousPhoneTransfer existingEntity = createPhoneEntity();
        SuspiciousPhoneTransfer updatedEntity = createPhoneEntity();
        updatedEntity.setBlocked(true);
        updatedEntity.setSuspicious(true);
        updatedEntity.setBlockedReason("Новая причина телефона");

        when(phoneRepo.findById(id)).thenReturn(Optional.of(existingEntity));
        when(phoneRepo.save(existingEntity)).thenReturn(updatedEntity);
        when(phoneMapper.toDto(updatedEntity)).thenReturn(dto);

        SuspiciousPhoneTransferDto result = service.updatePhone(id, dto);

        assertNotNull(result);
        assertTrue(result.isBlocked());
        assertTrue(result.isSuspicious());
        assertEquals("Новая причина телефона", result.getBlockedReason());
        verify(phoneRepo).findById(id);
        verify(phoneRepo).save(existingEntity);
    }

    @Test
    @DisplayName("Обновление аккаунта: Успех")
    void updateAccount_Success() {
        Long id = ID_VALID;
        SuspiciousAccountTransferDto dto = createAccountDto().toBuilder()
                .blocked(true)
                .suspicious(true)
                .blockedReason("Новая причина аккаунта")
                .build();

        SuspiciousAccountTransfer existingEntity = createAccountEntity();
        SuspiciousAccountTransfer updatedEntity = createAccountEntity();
        updatedEntity.setBlocked(true);
        updatedEntity.setSuspicious(true);
        updatedEntity.setBlockedReason("Новая причина аккаунта");

        when(accountRepo.findById(id)).thenReturn(Optional.of(existingEntity));
        when(accountRepo.save(existingEntity)).thenReturn(updatedEntity);
        when(accountMapper.toDto(updatedEntity)).thenReturn(dto);

        SuspiciousAccountTransferDto result = service.updateAccount(id, dto);

        assertNotNull(result);
        assertTrue(result.isBlocked());
        assertTrue(result.isSuspicious());
        assertEquals("Новая причина аккаунта", result.getBlockedReason());
        verify(accountRepo).findById(id);
        verify(accountRepo).save(existingEntity);
    }

    @Test
    @DisplayName("Получение всех телефонов: Успех")
    void getAllPhones_Success() {
        List<SuspiciousPhoneTransfer> entities = List.of(createPhoneEntity());
        List<SuspiciousPhoneTransferDto> dtos = List.of(createPhoneDto());

        when(phoneRepo.findAll()).thenReturn(entities);
        when(phoneMapper.toDto(any(SuspiciousPhoneTransfer.class))).thenReturn(dtos.get(0));

        List<SuspiciousPhoneTransferDto> result = service.getAllPhones();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(phoneRepo).findAll();
    }

    @Test
    @DisplayName("Получение всех аккаунтов: Успех")
    void getAllAccounts_Success() {
        List<SuspiciousAccountTransfer> entities = List.of(createAccountEntity());
        List<SuspiciousAccountTransferDto> dtos = List.of(createAccountDto());

        when(accountRepo.findAll()).thenReturn(entities);
        when(accountMapper.toDto(any(SuspiciousAccountTransfer.class))).thenReturn(dtos.get(0));

        List<SuspiciousAccountTransferDto> result = service.getAllAccounts();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(accountRepo).findAll();
    }

    private SuspiciousCardTransferDto createCardDto() {
        return SuspiciousCardTransferDto.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousCardTransfer createCardEntity() {
        return SuspiciousCardTransfer.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousPhoneTransferDto createPhoneDto() {
        return SuspiciousPhoneTransferDto.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousPhoneTransfer createPhoneEntity() {
        return SuspiciousPhoneTransfer.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousAccountTransferDto createAccountDto() {
        return SuspiciousAccountTransferDto.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

    private SuspiciousAccountTransfer createAccountEntity() {
        return SuspiciousAccountTransfer.builder()
                .id(ID_VALID)
                .blocked(TestConstants.BLOCKED_TRUE)
                .suspicious(TestConstants.SUSPICIOUS_TRUE)
                .blockedReason(TestConstants.REASON_BLOCKED)
                .suspiciousReason(TestConstants.REASON_SUSPICIOUS)
                .build();
    }

}
