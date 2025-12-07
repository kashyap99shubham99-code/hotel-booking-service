package com.epam.hotel.mapper;

import org.mapstruct.Mapper;

import com.epam.hotel.dto.RoomTypeDto;
import com.epam.hotel.entity.RoomType;

@Mapper(componentModel = "spring")
public interface RoomTypeMapper {

    RoomType toEntity(RoomTypeDto dto);

    RoomTypeDto toDto(RoomType entity);
}
