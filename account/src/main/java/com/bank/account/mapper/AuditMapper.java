package com.bank.account.mapper;

import com.bank.account.dto.AuditDto;
import com.bank.account.entity.AuditEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

//Маппер для преобразования между AuditEntity и AuditDto
@Mapper(componentModel = "spring")
public interface AuditMapper {

    AuditMapper INSTANCE = Mappers.getMapper(AuditMapper.class);

    AuditDto toDto(AuditEntity entity);

    AuditEntity toEntity(AuditDto dto);

    List<AuditDto> toDtoList(List<AuditEntity> entities);
}
