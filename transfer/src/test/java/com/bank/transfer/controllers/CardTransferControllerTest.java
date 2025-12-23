package com.bank.transfer.controllers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.services.CardTransferService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(CardTransferController.class)
public class CardTransferControllerTest {
    private static final String BASE_URL = "/api/card-transfers";
    private static final Long TEST_ID = 1L;
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CardTransferService cardTransferService;

    @Autowired
    private ObjectMapper objectMapper;

    private CardTransferDto cardTransferDto;

    @BeforeEach
    void setUp() {
        cardTransferDto = new CardTransferDto();
        cardTransferDto.setId(TEST_ID);
        cardTransferDto.setCardNumber(123L);
        cardTransferDto.setAmount(new BigDecimal("500.00"));
    }

    @Test
    void getAll_shouldReturnList() throws Exception {
        List<CardTransferDto> cardTransferDtos = Arrays.asList(cardTransferDto);

        when(cardTransferService.findAll()).thenReturn(cardTransferDtos);

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(cardTransferDtos)));

        verify(cardTransferService).findAll();
    }

    @Test
    void getById_shouldReturnCardTransfer() throws Exception {
        when(cardTransferService.findById(TEST_ID)).thenReturn(cardTransferDto);

        mockMvc.perform(get("/api/card-transfers/1"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(cardTransferDto)));

        verify(cardTransferService).findById(TEST_ID);
    }

    @Test
    void create_shouldCreateCardTransfer() throws Exception {
        when(cardTransferService.create(any())).thenReturn(cardTransferDto);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cardTransferDto)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(cardTransferDto)));

        verify(cardTransferService).create(any());
    }

    @Test
    void update_shouldUpdateCardTransfer() throws Exception {
        when(cardTransferService.update(eq(TEST_ID), any())).thenReturn(cardTransferDto);

        mockMvc.perform(put("/api/card-transfers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cardTransferDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(cardTransferDto)));

        verify(cardTransferService).update(eq(TEST_ID), any());
    }

    @Test
    void delete_shouldDeleteCardTransfer() throws Exception {
        mockMvc.perform(delete("/api/card-transfers/1"))
                .andExpect(status().isNoContent());

        verify(cardTransferService).delete(TEST_ID);
    }

    @Test
    void getById_shouldReturnNotFound_whenEntityNotExist() throws Exception {
        when(cardTransferService.findById(1L)).thenThrow(new EntityNotFoundException("Not found"));

        mockMvc.perform(get("/api/card-transfers/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAll_shouldReturnEmptyList() throws Exception {
        when(cardTransferService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }



}
