package com.bank.transfer.services;

import com.bank.transfer.dto.AccountTransferDto;

import java.util.List;

public interface AccountTransferService {
    AccountTransferDto create(AccountTransferDto dto);
    AccountTransferDto update(Long id, AccountTransferDto dto);
    AccountTransferDto findById(Long id);
    List<AccountTransferDto> findAll();
    void delete(Long id);

}