package com.epam.guest.mapper;

import org.mapstruct.Mapper;

import com.epam.guest.dto.StayHistoryDto;
import com.epam.guest.entity.StayHistory;

@Mapper(componentModel = "spring")
public interface StayHistoryMapper {

    StayHistoryDto toDto(StayHistory entity);

    StayHistory toEntity(StayHistoryDto dto);
}
