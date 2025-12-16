package com.bank.transfer.mapper;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.entities.AccountTransfer;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AccountTransferMapper {
    AccountTransfer toEntity(AccountTransferDto dto);
    AccountTransferDto toDto(AccountTransfer entity);
}