package com.epam.hotel.mapper;

import org.mapstruct.Mapper;

import com.epam.hotel.dto.HotelDto;
import com.epam.hotel.entity.Hotel;

@Mapper(componentModel = "spring", uses = { RoomMapper.class })
public interface HotelMapper {

    Hotel toEntity(HotelDto dto);

    HotelDto toDto(Hotel entity);
}
