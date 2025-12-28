package com.example.library.mapper;

import com.example.library.dto.user.UserCreateRequestDto;
import com.example.library.dto.user.UserResponseDto;
import com.example.library.dto.user.UserShortResponseDto;
import com.example.library.dto.user.UserUpdateRequestDto;
import com.example.library.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    User toEntity(UserCreateRequestDto dto);

    @Mapping(target = "roles", expression = "java(user.getRoles().stream().map(role -> role.getName()).collect(java.util.stream.Collectors.toSet()))")
    UserResponseDto toResponseDto(User user);

    UserShortResponseDto toShortResponseDto(User user);

    void updateEntityFromDto(UserUpdateRequestDto dto, @MappingTarget User user);
}