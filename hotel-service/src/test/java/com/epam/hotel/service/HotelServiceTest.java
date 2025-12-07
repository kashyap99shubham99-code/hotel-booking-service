package com.epam.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.epam.hotel.dto.HotelAddressDto;
import com.epam.hotel.dto.HotelDto;
import com.epam.hotel.entity.Hotel;
import com.epam.hotel.entity.HotelAddress;
import com.epam.hotel.mapper.HotelMapper;
import com.epam.hotel.repository.HotelRepository;

class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;   // ✅ IMPORTANT FIX

    @InjectMocks
    private HotelServiceImpl hotelService;

    private Hotel hotel;
    private HotelDto hotelDto;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        hotel = new Hotel();
        hotel.setHotelName("The Taj");
        hotel.setIsActive(true);

        HotelAddress address = new HotelAddress();
        address.setCity("Mumbai");
        hotel.setHotelAddress(address);

        hotelDto = new HotelDto();
        hotelDto.setHotelName("The Taj");
        hotelDto.setIsActive(true);

        HotelAddressDto addressDto = new HotelAddressDto();
        addressDto.setCity("Mumbai");
        hotelDto.setHotelAddress(addressDto);
    }

    @Test
    void addHotelTest() {
        when(hotelMapper.toEntity(hotelDto)).thenReturn(hotel); // ✅ MOCK MAPSTRUCT
        when(hotelRepository.save(hotel)).thenReturn(hotel);

        Hotel savedHotel = hotelService.addHotel(hotelDto);

        Assertions.assertAll(
                () -> assertNotNull(savedHotel),
                () -> assertEquals("The Taj", savedHotel.getHotelName()));
    }

    @Test
    void getHotelsTest() {
        ArrayList<Hotel> hotels = new ArrayList<>();
        hotels.add(hotel);

        when(hotelRepository.findAll()).thenReturn(hotels);

        assertEquals("The Taj", hotelService.getHotels().get(0).getHotelName());
    }

    @Test
    void getHotelByIdTest() {
        when(hotelRepository.findById(ArgumentMatchers.anyInt()))
                .thenReturn(Optional.of(hotel));

        assertEquals("The Taj", hotelService.getHotelById(1).getHotelName());
    }

    @Test
    void getHotelByNameTest() {
        when(hotelRepository.findByHotelName(ArgumentMatchers.anyString()))
                .thenReturn(hotel);

        assertEquals("The Taj", hotelService.getHotelsByName("The Taj").getHotelName());
    }

    @Test
    void updateHotelTest() {
        when(hotelRepository.findById(ArgumentMatchers.anyInt()))
                .thenReturn(Optional.of(hotel));

        when(hotelMapper.toEntity(hotelDto)).thenReturn(hotel); // ✅ IMPORTANT
        when(hotelRepository.save(hotel)).thenReturn(hotel);

        Hotel actualHotel = hotelService.updateHotel(hotelDto, 1);

        Assertions.assertEquals("The Taj", actualHotel.getHotelName());
    }

    @Test
    void deleteHotelTest() {
        when(hotelRepository.findById(ArgumentMatchers.anyInt()))
                .thenReturn(Optional.of(hotel));

        Hotel deleted = hotelService.deleteHotel(1);

        Assertions.assertEquals(deleted.getHotelName(), hotel.getHotelName());
    }
}
