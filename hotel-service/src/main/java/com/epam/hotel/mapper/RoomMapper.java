package com.epam.hotel.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.epam.hotel.dto.RoomDto;
import com.epam.hotel.entity.Room;

@Mapper(
        componentModel = "spring",
        uses = { RoomTypeMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE   // ✅ SAFELY IGNORES 'hotel'
)
public interface RoomMapper {

    Room toEntity(RoomDto dto);

    RoomDto toDto(Room entity);
}
