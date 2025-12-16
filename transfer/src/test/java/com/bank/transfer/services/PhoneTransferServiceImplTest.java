package com.bank.transfer.services;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.exception.NotFoundException;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.repositories.CardTransferRepository;
import com.bank.transfer.repositories.PhoneTransferRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PhoneTransferServiceImplTest {
    private PhoneTransferRepository phoneTransferRepository;
    private PhoneTransferMapper phoneTransferMapper;
    private PhoneTransferServiceImpl phoneTransferService;

    @BeforeEach
    void setUp() {
        phoneTransferRepository = mock(PhoneTransferRepository.class);
        phoneTransferMapper = mock(PhoneTransferMapper.class);
        phoneTransferService = new PhoneTransferServiceImpl(phoneTransferRepository, phoneTransferMapper);
    }

    @Test
    void create_shouldSaveAndReturnDto() {
        PhoneTransferDto dto = new PhoneTransferDto();
        PhoneTransfer entity = new PhoneTransfer();
        PhoneTransfer saved = new PhoneTransfer();
        PhoneTransferDto resultDto = new PhoneTransferDto();

        when(phoneTransferMapper.toEntity(dto)).thenReturn(entity);
        when(phoneTransferRepository.save(entity)).thenReturn(saved);
        when(phoneTransferMapper.toDto(saved)).thenReturn(resultDto);

        PhoneTransferDto result = phoneTransferService.create(dto);

        assertEquals(resultDto, result);
        verify(phoneTransferRepository).save(entity);
        verify(phoneTransferMapper).toEntity(dto);
        verify(phoneTransferMapper).toDto(saved);
    }

    @Test
    void update_shouldUpdateExistingEntity() {
        Long id = 1L;
        PhoneTransferDto dto = new PhoneTransferDto();
        PhoneTransfer existing = new PhoneTransfer();
        PhoneTransfer mapped = new PhoneTransfer();
        PhoneTransfer saved = new PhoneTransfer();
        PhoneTransferDto resultDto = new PhoneTransferDto();

        when(phoneTransferRepository.findById(id)).thenReturn(Optional.of(existing));
        when(phoneTransferMapper.toEntity(dto)).thenReturn(mapped);
        when(phoneTransferRepository.save(mapped)).thenReturn(saved);
        when(phoneTransferMapper.toDto(saved)).thenReturn(resultDto);

        PhoneTransferDto result = phoneTransferService.update(id, dto);

        assertEquals(resultDto, result);
        verify(phoneTransferRepository).findById(id);
        verify(phoneTransferRepository).save(mapped);
    }

    @Test
    void update_shouldThrowNotFound_ifEntityMissing() {
        Long id = 1L;
        PhoneTransferDto dto = new PhoneTransferDto();

        when(phoneTransferRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> phoneTransferService.update(id, dto));
    }

    @Test
    void findById_shouldReturnDto() {
        Long id = 1L;
        PhoneTransfer entity = new PhoneTransfer();
        PhoneTransferDto dto = new PhoneTransferDto();

        when(phoneTransferRepository.findById(id)).thenReturn(Optional.of(entity));
        when(phoneTransferMapper.toDto(entity)).thenReturn(dto);

        PhoneTransferDto result = phoneTransferService.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void findById_shouldThrowNotFound() {
        when(phoneTransferRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> phoneTransferService.findById(1L));
    }

    @Test
    void findAll_shouldReturnMappedList() {
        List<PhoneTransfer> entities = Arrays.asList(new PhoneTransfer(), new PhoneTransfer());
        List<PhoneTransferDto> dtos = Arrays.asList(new PhoneTransferDto(), new PhoneTransferDto());

        when(phoneTransferRepository.findAll()).thenReturn(entities);
        when(phoneTransferMapper.toDto(entities.get(0))).thenReturn(dtos.get(0));
        when(phoneTransferMapper.toDto(entities.get(1))).thenReturn(dtos.get(1));

        List<PhoneTransferDto> result = phoneTransferService.findAll();

        assertEquals(2, result.size());
        verify(phoneTransferRepository).findAll();
    }

    @Test
    void delete_shouldRemoveEntity() {
        Long id = 1L;

        when(phoneTransferRepository.existsById(id)).thenReturn(true);

        phoneTransferService.delete(id);

        verify(phoneTransferRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrowNotFound() {
        Long id = 1L;

        when(phoneTransferRepository.existsById(id)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> phoneTransferService.delete(id));
    }




}
