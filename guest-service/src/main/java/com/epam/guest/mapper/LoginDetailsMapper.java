package com.epam.guest.mapper;

import org.mapstruct.Mapper;

import com.epam.guest.dto.LoginDetails;
import com.epam.guest.entity.User;

@Mapper(componentModel = "spring")
public interface LoginDetailsMapper {

    LoginDetails toDto(User entity);

    User toEntity(LoginDetails dto);
}
