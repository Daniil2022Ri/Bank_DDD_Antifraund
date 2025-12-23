package com.bank.transfer.services;

import com.bank.transfer.dto.PhoneTransferDto;

import java.util.List;

public interface PhoneTransferService {
    PhoneTransferDto create(PhoneTransferDto dto);
    PhoneTransferDto update(Long id, PhoneTransferDto dto);
    PhoneTransferDto findById(Long id);
    List<PhoneTransferDto> findAll();
    void delete(Long id);

}
