package com.bank.transfer.controllers;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.services.AccountTransferService;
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


@WebMvcTest(AccountTransferController.class)
public class AccountTransferControllerTest {
    private static final String BASE_URL = "/api/account-transfers";
    private static final Long TEST_ID = 1L;
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountTransferService accountTransferService;

    @Autowired
    private ObjectMapper objectMapper;

    private AccountTransferDto accountTransferDto;

    @BeforeEach
    void setUp() {
        accountTransferDto = new AccountTransferDto();
        accountTransferDto.setId(TEST_ID);
        accountTransferDto.setAccountNumber(123L);
        accountTransferDto.setAmount(BigDecimal.valueOf(500.0));
    }

    @Test
    void getAll_shouldReturnList() throws Exception {
        List<AccountTransferDto> accountTransferDtos = Arrays.asList(accountTransferDto);

        when(accountTransferService.findAll()).thenReturn(accountTransferDtos);

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(accountTransferDtos)));

        verify(accountTransferService).findAll();
    }

    @Test
    void getById_shouldReturnAccountTransfer() throws Exception {
        when(accountTransferService.findById(TEST_ID)).thenReturn(accountTransferDto);

        mockMvc.perform(get("/api/account-transfers/1"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(accountTransferDto)));

        verify(accountTransferService).findById(TEST_ID);
    }

    @Test
    void create_shouldCreateAccountTransfer() throws Exception {
        when(accountTransferService.create(any())).thenReturn(accountTransferDto);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(accountTransferDto)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(accountTransferDto)));

        verify(accountTransferService).create(any());
    }

    @Test
    void update_shouldUpdateAccountTransfer() throws Exception {
        when(accountTransferService.update(eq(TEST_ID), any())).thenReturn(accountTransferDto);

        mockMvc.perform(put("/api/account-transfers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(accountTransferDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(accountTransferDto)));

        verify(accountTransferService).update(eq(TEST_ID), any());
    }

    @Test
    void delete_shouldDeleteAccountTransfer() throws Exception {
        mockMvc.perform(delete("/api/account-transfers/1"))
                .andExpect(status().isNoContent());

        verify(accountTransferService).delete(TEST_ID);
    }
    @Test
    void getById_shouldReturnNotFound_whenEntityNotExist() throws Exception {
        when(accountTransferService.findById(1L)).thenThrow(new EntityNotFoundException("Not found"));

        mockMvc.perform(get("/api/account-transfers/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAll_shouldReturnEmptyList() throws Exception {
        when(accountTransferService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

}
