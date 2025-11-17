package com.bank.authorization.utils;

import com.bank.authorization.dtos.user.UserDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Converter
@RequiredArgsConstructor
@Slf4j
public class UserDtoConverter implements AttributeConverter<UserDto, String> {
    private final ObjectMapper mapper;

    @Override
    public String convertToDatabaseColumn(UserDto userDto) {
        try {
            return userDto == null ? null : mapper.writeValueAsString(userDto);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserDto convertToEntityAttribute(String s) {
        try {
            return s == null ? null : mapper.readValue(s, UserDto.class);
        } catch (JsonProcessingException e) {
            log.error("Ошибка конвертации в сущность", e);
            throw new RuntimeException();
        }
    }
}
