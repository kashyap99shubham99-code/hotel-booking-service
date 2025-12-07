package com.epam.hotel.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.epam.hotel.dto.ApiResponse;
import com.epam.hotel.dto.HotelDto;
import com.epam.hotel.entity.Hotel;
import com.epam.hotel.mapper.HotelMapper;
import com.epam.hotel.service.HotelService;

@RestController
@RequestMapping("/v1/api/hotels")
public class HotelControllerImpl implements HotelController {

    private static final String SUCCESS = "Success";

    @Autowired
    private HotelService hotelService;

    @Autowired
    private HotelMapper hotelMapper;   // ✅ MAPSTRUCT INJECTION

    // ✅ FIXED: @RequestBody ADDED
    @Override
    @PostMapping
    public ApiResponse<HotelDto> addHotel(@RequestBody HotelDto hotelDto) {

        // ✅ DEBUG LINE — PASTE EXACTLY HERE
        System.out.println("DTO in Controller - hotelName = " + hotelDto.getHotelName());
        System.out.println("DTO in Controller - isActive = " + hotelDto.getIsActive());
        System.out.println("DTO in Controller - city = " +
                (hotelDto.getHotelAddress() != null ? hotelDto.getHotelAddress().getCity() : "ADDRESS IS NULL"));


        Hotel savedHotel = hotelService.addHotel(hotelDto);



        return new ApiResponse<>(
                hotelMapper.toDto(savedHotel),   // ✅ MapStruct
                LocalDate.now(),
                "Hotel added into DB."
        );
    }

    @Override
    @GetMapping
    public ApiResponse<List<HotelDto>> getHotels() {

        List<Hotel> hotels = hotelService.getHotels();

        List<HotelDto> hotelDtos = hotels.stream()
                .map(hotelMapper::toDto)   // ✅ MapStruct
                .collect(Collectors.toList());

        return new ApiResponse<>(
                hotelDtos,
                LocalDate.now(),
                SUCCESS
        );
    }

    // ✅ FIXED: @PathVariable ADDED
    @Override
    @GetMapping("/{hotelId}")
    public ApiResponse<HotelDto> getHotelById(@PathVariable int hotelId) {

        return new ApiResponse<>(
                hotelMapper.toDto(hotelService.getHotelById(hotelId)), // ✅ MapStruct
                LocalDate.now(),
                SUCCESS
        );
    }

    // ✅ FIXED: @RequestBody + @PathVariable ADDED
    @Override
    @PutMapping("/{hotelId}")
    public ApiResponse<HotelDto> updateHotel(@RequestBody HotelDto hotelDto,
                                             @PathVariable int hotelId) {

        return new ApiResponse<>(
                hotelMapper.toDto(hotelService.updateHotel(hotelDto, hotelId)), // ✅ MapStruct
                LocalDate.now(),
                "Hotel details updated successfully."
        );
    }

    // ✅ FIXED: @PathVariable ADDED
    @Override
    @DeleteMapping("/{hotelId}")
    public ApiResponse<HotelDto> deleteHotel(@PathVariable int hotelId) {

        return new ApiResponse<>(
                hotelMapper.toDto(hotelService.deleteHotel(hotelId)), // ✅ MapStruct
                LocalDate.now(),
                "Hotel deleted successfully."
        );
    }

    // ✅ FIXED: @PathVariable ADDED
    @Override
    @GetMapping("/name/{name}")
    public ApiResponse<HotelDto> getHotelByName(@PathVariable String name) {

        return new ApiResponse<>(
                hotelMapper.toDto(hotelService.getHotelsByName(name)), // ✅ MapStruct
                LocalDate.now(),
                SUCCESS
        );
    }
}
