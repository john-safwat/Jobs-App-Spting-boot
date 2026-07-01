package com.john.study.jops_app.features.auth.mapper;

import com.john.study.jops_app.features.auth.dto.RegisterRequestDto;
import com.john.study.jops_app.features.auth.dto.UserDto;
import com.john.study.jops_app.features.auth.entity.User;
import com.john.study.jops_app.features.auth.entity.UserRole;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "id", target = "userId")
    @Mapping(source = "roles", target = "roles", qualifiedByName = "rolesToString")
    UserDto mapUserToUserDto(User user);
    User mapUserDtoToUser(RegisterRequestDto user);


    @Named("rolesToString")
    default String rolesToString(Set<UserRole> roles) {
        if (roles == null) return null;
        return roles.stream()
                .map(UserRole::name)
                .collect(Collectors.joining(","));
    }
}
