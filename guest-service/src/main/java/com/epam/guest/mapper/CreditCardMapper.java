package com.epam.guest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.epam.guest.dto.CreditCardDto;
import com.epam.guest.entity.CreditCard;

@Mapper(componentModel = "spring")
public interface CreditCardMapper {

    // ✅ Entity → DTO
    // ✅ DTO does NOT have 'user', so NOTHING to ignore here
    CreditCardDto toDto(CreditCard entity);

    // ✅ DTO → Entity
    // ✅ Entity HAS 'user', but DTO does not carry it → ignore safely
    @Mapping(target = "user", ignore = true)
    CreditCard toEntity(CreditCardDto dto);

}
