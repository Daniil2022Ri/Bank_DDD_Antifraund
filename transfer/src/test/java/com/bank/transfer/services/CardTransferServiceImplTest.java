package com.bank.transfer.services;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.exception.NotFoundException;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.repositories.AccountTransferRepository;
import com.bank.transfer.repositories.CardTransferRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class CardTransferServiceImplTest {
    private CardTransferRepository cardTransferRepository;
    private CardTransferMapper cardTransferMapper;
    private CardTransferServiceImpl cardTransferService;

    @BeforeEach
    void setUp() {
        cardTransferRepository = mock(CardTransferRepository.class);
        cardTransferMapper = mock(CardTransferMapper.class);
        cardTransferService = new CardTransferServiceImpl(cardTransferRepository, cardTransferMapper);
    }

    @Test
    void create_shouldSaveAndReturnDto() {
        CardTransferDto dto = new CardTransferDto();
        CardTransfer entity = new CardTransfer();
        CardTransfer saved = new CardTransfer();
        CardTransferDto resultDto = new CardTransferDto();

        when(cardTransferMapper.toEntity(dto)).thenReturn(entity);
        when(cardTransferRepository.save(entity)).thenReturn(saved);
        when(cardTransferMapper.toDto(saved)).thenReturn(resultDto);

        CardTransferDto result = cardTransferService.create(dto);

        assertEquals(resultDto, result);
        verify(cardTransferRepository).save(entity);
        verify(cardTransferMapper).toEntity(dto);
        verify(cardTransferMapper).toDto(saved);
    }

    @Test
    void update_shouldUpdateExistingEntity() {
        Long id = 1L;
        CardTransferDto dto = new CardTransferDto();
        CardTransfer existing = new CardTransfer();
        CardTransfer mapped = new CardTransfer();
        CardTransfer saved = new CardTransfer();
        CardTransferDto resultDto = new CardTransferDto();

        when(cardTransferRepository.findById(id)).thenReturn(Optional.of(existing));
        when(cardTransferMapper.toEntity(dto)).thenReturn(mapped);
        when(cardTransferRepository.save(mapped)).thenReturn(saved);
        when(cardTransferMapper.toDto(saved)).thenReturn(resultDto);

        CardTransferDto result = cardTransferService.update(id, dto);

        assertEquals(resultDto, result);
        verify(cardTransferRepository).findById(id);
        verify(cardTransferRepository).save(mapped);
    }

    @Test
    void update_shouldThrowNotFound_ifEntityMissing() {
        Long id = 1L;
        CardTransferDto dto = new CardTransferDto();

        when(cardTransferRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> cardTransferService.update(id, dto));
    }

    @Test
    void findById_shouldReturnDto() {
        Long id = 1L;
        CardTransfer entity = new CardTransfer();
        CardTransferDto dto = new CardTransferDto();

        when(cardTransferRepository.findById(id)).thenReturn(Optional.of(entity));
        when(cardTransferMapper.toDto(entity)).thenReturn(dto);

        CardTransferDto result = cardTransferService.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void findById_shouldThrowNotFound() {
        when(cardTransferRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> cardTransferService.findById(1L));
    }

    @Test
    void findAll_shouldReturnMappedList() {
        List<CardTransfer> entities = Arrays.asList(new CardTransfer(), new CardTransfer());
        List<CardTransferDto> dtos = Arrays.asList(new CardTransferDto(), new CardTransferDto());

        when(cardTransferRepository.findAll()).thenReturn(entities);
        when(cardTransferMapper.toDto(entities.get(0))).thenReturn(dtos.get(0));
        when(cardTransferMapper.toDto(entities.get(1))).thenReturn(dtos.get(1));

        List<CardTransferDto> result = cardTransferService.findAll();

        assertEquals(2, result.size());
        verify(cardTransferRepository).findAll();
    }

    @Test
    void delete_shouldRemoveEntity() {
        Long id = 1L;

        when(cardTransferRepository.existsById(id)).thenReturn(true);

        cardTransferService.delete(id);

        verify(cardTransferRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrowNotFound() {
        Long id = 1L;

        when(cardTransferRepository.existsById(id)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> cardTransferService.delete(id));
    }




}
