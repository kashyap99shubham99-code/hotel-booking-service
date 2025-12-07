package com.epam.guest;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.epam.guest.dto.ApiResponse;
import com.epam.guest.dto.CreditCardDto;
import com.epam.guest.dto.ProfileDto;
import com.epam.guest.dto.UserDto;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GuestApplicationTest {

    @LocalServerPort   // ✅ AUTO-INJECTED RANDOM PORT
    private int port;

    @Autowired
    private RestTemplate restTemplate;

    private UserDto userDto;

    @BeforeEach
    void beforeEach() {
        userDto = new UserDto();
        userDto.setStatus(true);
        userDto.setUserName("mls1239");
        userDto.setPassword("test");

        List<CreditCardDto> creditCards = new ArrayList<>();
        creditCards.add(new CreditCardDto(
                1,
                1234567890L,
                "12/24",
                "Md. Mahir Labib",
                "Visa"
        ));
        userDto.setCreditCards(creditCards);

        userDto.setProfile(
                new ProfileDto(
                        1,
                        "Md. Mahir",
                        "Labib",
                        "mahir@gmail.com",
                        1712232327L,
                        "Data",
                        "Gulshan",
                        "Dhaka",
                        1212,
                        "Bangladesh"
                )
        );
    }

    @Test
    void addUserTest() {

        String url = "http://localhost:" + port + "/v1/api/users";  // ✅ FIXED

        ResponseEntity<ApiResponse> response =
                restTemplate.postForEntity(url, userDto, ApiResponse.class);

        Assertions.assertNotNull(response.getBody());
        Assertions.assertNotNull(response.getBody().getData());
    }
}
