package com.epam.guest.service;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.epam.guest.dto.ProfileDto;
import com.epam.guest.dto.UserDto;
import com.epam.guest.entity.Profile;
import com.epam.guest.entity.User;
import com.epam.guest.mapper.UserMapper;
import com.epam.guest.repository.GuestRepository;

@SpringBootTest
class GuestServiceTest {

    @Autowired
    private GuestService guestService;

    // ✅ MapStruct mapper BEAN (AUTO-GENERATED)
    @Autowired
    private UserMapper userMapper;

    @MockBean
    private GuestRepository guestRepository;

    private User user;
    private UserDto userDto;

    @BeforeEach
    void setup() {

        // ✅ Entity Setup
        Profile profile = new Profile();
        profile.setFirstName("Test");
        profile.setLastName("User");
        profile.setEmailid("test@test.com");
        profile.setMobileNumber(9999999999L);
        profile.setPinCode(560001);

        user = new User();
        user.setId(1);
        user.setUserName("test");
        user.setPassword("pass");
        user.setStatus(true);
        user.setProfile(profile);
        user.setCreditCards(new ArrayList<>());
        user.setStayHistory(new ArrayList<>());

        // ✅ DTO Setup
        ProfileDto profileDto = new ProfileDto();
        profileDto.setFirstName("Test");
        profileDto.setLastName("User");
        profileDto.setEmailid("test@test.com");
        profileDto.setMobileNumber(9999999999L);
        profileDto.setPinCode(560001);

        userDto = new UserDto();
        userDto.setUserName("test");
        userDto.setPassword("pass");
        userDto.setStatus(true);
        userDto.setProfile(profileDto);
        userDto.setCreditCards(new ArrayList<>());
    }

    // ✅ GET USER BY ID TEST
    @Test
    void testGetUserById() {

        when(guestRepository.findById(1)).thenReturn(Optional.of(user));

        User result = guestService.getUserById(1);

        assertNotNull(result);
        assertEquals("test", result.getUserName());
    }

    // ✅ ADD USER TEST
    @Test
    void testAddUser() {

        User entity = userMapper.toEntity(userDto);

        when(guestRepository.save(org.mockito.ArgumentMatchers.any(User.class)))
                .thenReturn(entity);

        User result = guestService.addUser(userDto);

        assertNotNull(result);
        assertEquals("test", result.getUserName());
    }
}
