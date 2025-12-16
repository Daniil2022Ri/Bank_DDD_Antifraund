package com.bank.transfer.mapper;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import com.bank.transfer.entities.CardTransfer;
import com.bank.transfer.entities.PhoneTransfer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransferMapper {
    AccountTransfer toEntity(AccountTransferDto dto);
    AccountTransferDto toDto(AccountTransfer entity);

    CardTransfer toEntity(CardTransferDto dto);
    CardTransferDto toDto(CardTransfer entity);

    PhoneTransfer toEntity(PhoneTransferDto dto);
    PhoneTransferDto toDto(PhoneTransfer entity);
}
