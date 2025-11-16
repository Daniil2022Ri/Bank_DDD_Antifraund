package com.bank.transfer.services;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;

public interface TransferService {
    AccountTransferDto transferByAccount(AccountTransferDto dto);
    CardTransferDto transferByCard(CardTransferDto dto);
    PhoneTransferDto transferByPhone(PhoneTransferDto dto);
}
