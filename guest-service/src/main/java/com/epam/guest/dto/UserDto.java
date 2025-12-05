package com.epam.guest.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private int id;

    private Boolean status;

    private ProfileDto profile;

    private List<CreditCardDto> creditCards;

    private List<StayHistoryDto> stayHistory;

    private String userName;

    private String password;
}
