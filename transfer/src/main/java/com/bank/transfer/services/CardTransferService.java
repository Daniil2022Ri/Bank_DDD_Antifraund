package com.bank.transfer.services;

import com.bank.transfer.dto.CardTransferDto;

import java.util.List;

public interface CardTransferService {
    CardTransferDto create(CardTransferDto dto);
    CardTransferDto update(Long id, CardTransferDto dto);
    CardTransferDto findById(Long id);
    List<CardTransferDto> findAll();
    void delete(Long id);
}
