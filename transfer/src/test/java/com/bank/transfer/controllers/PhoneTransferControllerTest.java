package com.bank.transfer.controllers;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import com.bank.transfer.services.PhoneTransferService;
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


@WebMvcTest(PhoneTransferController.class)
public class PhoneTransferControllerTest {
    private static final String BASE_URL = "/api/phone-transfers";
    private static final Long TEST_ID = 1L;
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PhoneTransferService phoneTransferService;

    @Autowired
    private ObjectMapper objectMapper;

    private PhoneTransferDto phoneTransferDto;

    @BeforeEach
    void setUp() {
        phoneTransferDto = new PhoneTransferDto();
        phoneTransferDto.setId(TEST_ID);
        phoneTransferDto.setPhoneNumber(123L);
        phoneTransferDto.setAmount(BigDecimal.valueOf(500.0));
    }

    @Test
    void getAll_shouldReturnList() throws Exception {
        List<PhoneTransferDto> phoneTransferDtos = Arrays.asList(phoneTransferDto);

        when(phoneTransferService.findAll()).thenReturn(phoneTransferDtos);

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(phoneTransferDtos)));

        verify(phoneTransferService).findAll();
    }

    @Test
    void getById_shouldReturnPhoneTransfer() throws Exception {
        when(phoneTransferService.findById(TEST_ID)).thenReturn(phoneTransferDto);

        mockMvc.perform(get("/api/phone-transfers/1"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(phoneTransferDto)));

        verify(phoneTransferService).findById(TEST_ID);
    }

    @Test
    void create_shouldCreatePhoneTransfer() throws Exception {
        when(phoneTransferService.create(any())).thenReturn(phoneTransferDto);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(phoneTransferDto)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(phoneTransferDto)));

        verify(phoneTransferService).create(any());
    }

    @Test
    void update_shouldUpdatePhoneTransfer() throws Exception {
        when(phoneTransferService.update(eq(TEST_ID), any())).thenReturn(phoneTransferDto);

        mockMvc.perform(put("/api/phone-transfers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(phoneTransferDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(phoneTransferDto)));

        verify(phoneTransferService).update(eq(TEST_ID), any());
    }

    @Test
    void delete_shouldDeletePhoneTransfer() throws Exception {
        mockMvc.perform(delete("/api/phone-transfers/1"))
                .andExpect(status().isNoContent());

        verify(phoneTransferService).delete(TEST_ID);
    }

    @Test
    void getById_shouldReturnNotFound_whenEntityNotExist() throws Exception {
        when(phoneTransferService.findById(1L)).thenThrow(new EntityNotFoundException("Not found"));

        mockMvc.perform(get("/api/phone-transfers/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAll_shouldReturnEmptyList() throws Exception {
        when(phoneTransferService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

}
