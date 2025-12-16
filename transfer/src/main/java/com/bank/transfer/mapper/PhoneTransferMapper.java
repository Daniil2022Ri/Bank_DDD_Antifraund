package com.bank.transfer.mapper;

import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entities.PhoneTransfer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PhoneTransferMapper {
    PhoneTransfer toEntity(PhoneTransferDto dto);
    PhoneTransferDto toDto(PhoneTransfer entity);
}
