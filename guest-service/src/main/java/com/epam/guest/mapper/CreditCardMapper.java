package com.epam.guest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.epam.guest.dto.CreditCardDto;
import com.epam.guest.entity.CreditCard;

@Mapper(componentModel = "spring")
public interface CreditCardMapper {

    // Convert DTO → Entity (ignore user because DTO does not contain user)
    @Mapping(target = "user", ignore = true)
    CreditCard toEntity(CreditCardDto dto);

    // Convert Entity → DTO (ignore user to avoid circular reference)
    @Mapping(target = "user", ignore = true)
    CreditCardDto toDto(CreditCard entity);
}
