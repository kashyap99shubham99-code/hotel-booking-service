package com.epam.guest.mapper;

import org.mapstruct.Mapper;
import com.epam.guest.dto.ProfileDto;
import com.epam.guest.entity.Profile;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileDto toDto(Profile entity);

    Profile toEntity(ProfileDto dto);
}
