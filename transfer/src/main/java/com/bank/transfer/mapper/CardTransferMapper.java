package com.bank.transfer.mapper;

import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.entities.CardTransfer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CardTransferMapper {
    CardTransfer toEntity(CardTransferDto dto);
    CardTransferDto toDto(CardTransfer entity);
}
