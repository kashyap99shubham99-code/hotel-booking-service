package com.epam.guest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.epam.guest.dto.UserDto;
import com.epam.guest.entity.CreditCard;
import com.epam.guest.entity.User;
import com.epam.guest.exception.GuestNotFoundException;
import com.epam.guest.mapper.UserMapper;
import com.epam.guest.repository.GuestRepository;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private UserMapper userMapper;   // MapStruct mapper

    @Override
    public User addUser(UserDto userDto) {
        User userEntity = userMapper.toEntity(userDto);
        return guestRepository.save(userEntity);
    }

    @Override
    public List<User> getUsers() {
        return guestRepository.findByStatus(true);
    }

    @Override
    public User getUserById(int userId) {
        return guestRepository.findById(userId)
                .orElseThrow(() -> new GuestNotFoundException("Unable to find the User"));
    }

    @Override
    public User updateUser(UserDto userDto, int userId) {

        User updatedData = userMapper.toEntity(userDto);   // Convert DTO → Entity using MapStruct
        User existingUser = getUserById(userId);

        // ---- MANUALLY UPDATE ALLOWED FIELDS ----
        existingUser.setProfile(updatedData.getProfile());
        existingUser.setStatus(updatedData.getStatus());
        existingUser.setStayHistory(updatedData.getStayHistory());

        // Fix credit card parent mapping
        if (updatedData.getCreditCards() != null) {
            for (CreditCard card : updatedData.getCreditCards()) {
                card.setUser(existingUser);
            }
        }
        existingUser.setCreditCards(updatedData.getCreditCards());

        return guestRepository.save(existingUser);
    }

    @Override
    public String deleteUser(int userId) {
        guestRepository.deleteById(userId);
        return "User " + userId + " has been deleted";
    }

    @Override
    public User getUserByUserName(String username) {
        return guestRepository.findByUserName(username)
                .orElseThrow(() -> new GuestNotFoundException("Unable to find the User"));
    }
}
