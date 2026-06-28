package com.john.study.jops_app.features.auth.mapper;

import com.john.study.jops_app.features.auth.dto.RegisterRequestDto;
import com.john.study.jops_app.features.auth.dto.UserDto;
import com.john.study.jops_app.features.auth.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "id", target = "userId")
    UserDto mapUserToUserDto(User user);
    User mapUserDtoToUser(RegisterRequestDto user);
}
