package com.bank.authorization.mappers;

import com.bank.authorization.dtos.user.UserDto;
import com.bank.authorization.entities.User;
import lombok.Generated;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
@Generated
public interface UserMapper {

    @Mapping(source = "profileId", target = "profile")
    UserDto toDto(User user);
    @Mapping(source = "profile", target = "profileId")
    User toEntity(UserDto userDto);
}
