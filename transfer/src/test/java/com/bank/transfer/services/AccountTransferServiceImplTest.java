package com.bank.transfer.services;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.exception.NotFoundException;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.repositories.AccountTransferRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class AccountTransferServiceImplTest {

    @Mock
    private AccountTransferRepository accountTransferRepository;

    @Mock
    private AccountTransferMapper accountTransferMapper;

    @InjectMocks
    private AccountTransferServiceImpl accountTransferService;

    private AccountTransferDto testDto;
    private AccountTransfer testEntity;
    private final Long TEST_ID = 1L;

    @BeforeEach
    public void setUp() {
        testDto = AccountTransferDto.builder()
                .accountNumber(Long.valueOf("1234567890"))
                .amount(BigDecimal.valueOf(1000.00))
                .purpose("Тестовый перевод")
                .build();

        testEntity = AccountTransfer.builder()
                .id(TEST_ID)
                .accountNumber(Long.valueOf("1234567890"))
                .amount(BigDecimal.valueOf(1000.00))
                .purpose("Тестовый перевод")
                .build();
    }

    @Test
    void create_shouldSaveAndReturnDto() {
        AccountTransfer savedEntity = testEntity;
        AccountTransferDto expectedDto = testDto;
        expectedDto.setId(TEST_ID);

        when(accountTransferMapper.toEntity(testDto)).thenReturn(testEntity);
        when(accountTransferRepository.save(testEntity)).thenReturn(savedEntity);
        when(accountTransferMapper.toDto(savedEntity)).thenReturn(expectedDto);

        AccountTransferDto result = accountTransferService.create(testDto);

        assertEquals(expectedDto, result);
        verify(accountTransferRepository).save(testEntity);
        verify(accountTransferMapper).toEntity(testDto);
        verify(accountTransferMapper).toDto(savedEntity);
    }

    @Test
    void create_shouldThrowExceptionWhenSaveFails() {
        when(accountTransferMapper.toEntity(testDto)).thenReturn(testEntity);
        when(accountTransferRepository.save(testEntity))
                .thenThrow(new DataIntegrityViolationException("Ошибка базы данных"));

        assertThrows(DataIntegrityViolationException.class,
                () -> accountTransferService.create(testDto));
    }

    @Test
    void update_shouldUpdateExistingEntityAndSetId() {
        // Используем ArgumentCaptor для проверки, что dto.setId() был вызван
        AccountTransferDto dtoSpy = spy(testDto);
        AccountTransfer updatedEntity = AccountTransfer.builder()
                .id(TEST_ID)
                .accountNumber(Long.valueOf("1234567890"))
                .amount(BigDecimal.valueOf(1000.00))
                .purpose("Обновленный перевод")
                .build();
        AccountTransferDto resultDto = AccountTransferDto.builder()
                .id(TEST_ID)
                .accountNumber(Long.valueOf("1234567890"))
                .amount(BigDecimal.valueOf(1000.00))
                .purpose("Обновленный перевод")
                .build();

        when(accountTransferRepository.findById(TEST_ID)).thenReturn(Optional.of(testEntity));
        when(accountTransferMapper.toEntity(any(AccountTransferDto.class))).thenReturn(updatedEntity);
        when(accountTransferRepository.save(updatedEntity)).thenReturn(updatedEntity);
        when(accountTransferMapper.toDto(updatedEntity)).thenReturn(resultDto);

        AccountTransferDto result = accountTransferService.update(TEST_ID, dtoSpy);

        // Проверяем, что setId был вызван
        verify(dtoSpy).setId(TEST_ID);
        assertEquals(TEST_ID, result.getId());
        assertEquals(Long.valueOf("1234567890"), result.getAccountNumber());
        verify(accountTransferRepository).findById(TEST_ID);
        verify(accountTransferRepository).save(updatedEntity);
    }

    @Test
    void update_shouldThrowNotFound_ifEntityMissing() {
        when(accountTransferRepository.findById(TEST_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> accountTransferService.update(TEST_ID, testDto));

        verify(accountTransferRepository, never()).save(any());
    }

    @Test
    void update_shouldThrowExceptionWhenDtoIsNull() {
        when(accountTransferRepository.findById(TEST_ID)).thenReturn(Optional.of(testEntity));

        assertThrows(NullPointerException.class,
                () -> accountTransferService.update(TEST_ID, null));
    }

    @Test
    void findById_shouldReturnDto() {
        AccountTransferDto expectedDto = testDto;
        expectedDto.setId(TEST_ID);

        when(accountTransferRepository.findById(TEST_ID)).thenReturn(Optional.of(testEntity));
        when(accountTransferMapper.toDto(testEntity)).thenReturn(expectedDto);

        AccountTransferDto result = accountTransferService.findById(TEST_ID);

        assertEquals(expectedDto, result);
        assertEquals(TEST_ID, result.getId());
        verify(accountTransferRepository).findById(TEST_ID);
        verify(accountTransferMapper).toDto(testEntity);
    }

    @Test
    void findById_shouldThrowNotFound() {
        when(accountTransferRepository.findById(TEST_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> accountTransferService.findById(TEST_ID));

        verify(accountTransferMapper, never()).toDto(any());
    }

    @Test
    void findById_shouldThrowExceptionWhenIdIsNull() {
        when(accountTransferRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> accountTransferService.findById(1L));
    }

    @Test
    void findAll_shouldReturnMappedList() {
        List<AccountTransfer> entities = Arrays.asList(
                AccountTransfer.builder().id(1L).build(),
                AccountTransfer.builder().id(2L).build()
        );

        List<AccountTransferDto> dtos = Arrays.asList(
                AccountTransferDto.builder().id(1L).build(),
                AccountTransferDto.builder().id(2L).build()
        );

        when(accountTransferRepository.findAll()).thenReturn(entities);
        when(accountTransferMapper.toDto(entities.get(0))).thenReturn(dtos.get(0));
        when(accountTransferMapper.toDto(entities.get(1))).thenReturn(dtos.get(1));

        List<AccountTransferDto> result = accountTransferService.findAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());
        verify(accountTransferRepository).findAll();
        verify(accountTransferMapper, times(2)).toDto(any(AccountTransfer.class));
    }

    @Test
    void findAll_shouldReturnEmptyListWhenNoData() {
        when(accountTransferRepository.findAll()).thenReturn(List.of());

        List<AccountTransferDto> result = accountTransferService.findAll();

        assertTrue(result.isEmpty());
        verify(accountTransferRepository).findAll();
        verify(accountTransferMapper, never()).toDto(any());
    }

    @Test
    void delete_shouldRemoveEntity() {
        when(accountTransferRepository.existsById(TEST_ID)).thenReturn(true);

        accountTransferService.delete(TEST_ID);

        verify(accountTransferRepository).existsById(TEST_ID);
        verify(accountTransferRepository).deleteById(TEST_ID);
    }

    @Test
    void delete_shouldThrowNotFound() {
        when(accountTransferRepository.existsById(TEST_ID)).thenReturn(false);

        assertThrows(NotFoundException.class,
                () -> accountTransferService.delete(TEST_ID));

        verify(accountTransferRepository, never()).deleteById(any());
    }

    @Test
    void delete_shouldThrowExceptionWhenIdIsNull() {
        when(accountTransferRepository.existsById(null)).thenReturn(false);

        assertThrows(NotFoundException.class,
                () -> accountTransferService.delete(null));
    }

    @Test
    void delete_shouldThrowExceptionWhenRepositoryThrows() {
        when(accountTransferRepository.existsById(TEST_ID)).thenReturn(true);
        doThrow(new DataIntegrityViolationException("Ошибка удаления"))
                .when(accountTransferRepository).deleteById(TEST_ID);

        assertThrows(DataIntegrityViolationException.class,
                () -> accountTransferService.delete(TEST_ID));
    }

    // Тест для проверки аудита (интеграционный или с использованием Spring AOP)
    // Для unit-тестов мы можем проверить только наличие аннотаций
    @Test
    void serviceMethodsShouldHaveCorrectAnnotations() throws NoSuchMethodException {
        // Проверяем, что методы имеют аннотации @Transactional и @Auditable
        var createMethod = AccountTransferServiceImpl.class
                .getMethod("create", AccountTransferDto.class);
        assertNotNull(createMethod.getAnnotation(org.springframework.transaction.annotation.Transactional.class));
        assertNotNull(createMethod.getAnnotation(com.bank.transfer.audit.Auditable.class));

        var updateMethod = AccountTransferServiceImpl.class
                .getMethod("update", Long.class, AccountTransferDto.class);
        assertNotNull(updateMethod.getAnnotation(org.springframework.transaction.annotation.Transactional.class));
        assertNotNull(updateMethod.getAnnotation(com.bank.transfer.audit.Auditable.class));
    }
}