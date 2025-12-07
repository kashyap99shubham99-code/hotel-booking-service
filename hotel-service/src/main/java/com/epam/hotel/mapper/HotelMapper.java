package com.epam.hotel.mapper;

import org.mapstruct.Mapper;

import com.epam.hotel.dto.HotelDto;
import com.epam.hotel.entity.Hotel;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    // ✅ ENTITY → DTO
    HotelDto toDto(Hotel hotel);

    // ✅ DTO → ENTITY (THIS WAS MISSING OR WRONG)
    Hotel toEntity(HotelDto dto);
}
