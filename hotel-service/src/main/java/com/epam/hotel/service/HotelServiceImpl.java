package com.epam.hotel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.epam.hotel.dto.HotelDto;
import com.epam.hotel.entity.Hotel;
import com.epam.hotel.exception.HotelNotFoundException;
import com.epam.hotel.mapper.HotelMapper;
import com.epam.hotel.repository.HotelRepository;

@Service
@Transactional
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private HotelMapper hotelMapper;   // ✅ MAPSTRUCT INJECTION

    // ✅ FINAL FIXED VERSION — SAFE & COMPLETE
    @Override
    public Hotel addHotel(HotelDto hotelDto) {

        // ✅ DTO → ENTITY mapping via MapStruct
        Hotel hotel = hotelMapper.toEntity(hotelDto);

        // ✅ Safety: ensure bidirectional mapping for rooms (if present)
        if (hotel.getRooms() != null) {
            hotel.getRooms().forEach(room -> room.setHotel(hotel));
        }

        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotelById(int hotelId) {
        Optional<Hotel> optionalHotel = hotelRepository.findById(hotelId);
        if (!optionalHotel.isPresent()) {
            throw new HotelNotFoundException("Hotel not found with id: " + hotelId);
        }
        return optionalHotel.get();
    }

    // ✅ FINAL FIXED VERSION — SAFE UPDATE
    @Override
    public Hotel updateHotel(HotelDto hotelDto, int hotelId) {

        Hotel existingHotel = getHotelById(hotelId);

        Hotel updatedHotel = hotelMapper.toEntity(hotelDto);  // ✅ MapStruct mapping

        // ✅ Update only required fields
        existingHotel.setHotelName(updatedHotel.getHotelName());
        existingHotel.setIsActive(updatedHotel.getIsActive());
        existingHotel.setHotelAddress(updatedHotel.getHotelAddress());

        // ✅ Safe room update with FK binding
        if (updatedHotel.getRooms() != null) {
            updatedHotel.getRooms().forEach(room -> room.setHotel(existingHotel));
            existingHotel.setRooms(updatedHotel.getRooms());
        }

        return hotelRepository.save(existingHotel);
    }

    @Override
    public Hotel deleteHotel(int hotelId) {
        Hotel hotel = getHotelById(hotelId);
        hotelRepository.deleteById(hotelId);
        return hotel;
    }

    @Override
    public Hotel getHotelsByName(String name) {
        Hotel hotel = hotelRepository.findByHotelName(name);
        if (hotel != null) {
            return hotel;
        } else {
            throw new HotelNotFoundException("Hotel not found with name: " + name);
        }
    }

}
