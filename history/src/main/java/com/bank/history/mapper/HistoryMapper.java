package com.bank.history.mapper;

import com.bank.history.dto.HistoryDto;
import com.bank.history.entity.History;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HistoryMapper {

    HistoryDto toDto(History history);

    History toEntity(HistoryDto historyDto);

    java.util.List<HistoryDto> toDtoList(java.util.List<History> histories);
}
