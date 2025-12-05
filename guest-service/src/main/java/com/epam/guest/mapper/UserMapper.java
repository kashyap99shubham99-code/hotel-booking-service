package com.epam.guest.mapper;

import org.mapstruct.Mapper;

import com.epam.guest.dto.UserDto;
import com.epam.guest.entity.User;

@Mapper(
        componentModel = "spring",
        uses = {
                ProfileMapper.class,
                CreditCardMapper.class,
                StayHistoryMapper.class
        }
)
public interface UserMapper {

    UserDto toDto(User entity);

    User toEntity(UserDto dto);
}
