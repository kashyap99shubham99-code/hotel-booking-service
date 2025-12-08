package com.epam.reservation.mapper;

import org.mapstruct.Mapper;

import com.epam.reservation.dto.ReservationDto;
import com.epam.reservation.entity.Reservation;

@Mapper(componentModel = "spring")   // ✅ Spring + MapStruct Integration
public interface ReservationMapper {

    // ✅ DTO → Entity
    Reservation toEntity(ReservationDto dto);

    // ✅ Entity → DTO
    ReservationDto toDto(Reservation entity);
}
