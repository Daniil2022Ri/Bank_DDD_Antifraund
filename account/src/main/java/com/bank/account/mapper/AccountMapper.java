package com.bank.account.mapper;

import com.bank.account.dto.AccountDto;
import com.bank.account.entity.AccountEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

//Маппер для преобразования между AccountEntity и AccountDto
@Mapper(componentModel = "spring")
public interface AccountMapper {

    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    AccountDto toDto(AccountEntity entity);

    AccountEntity toEntity(AccountDto dto);

    List<AccountDto> toDtoList(List<AccountEntity> entities);
}
