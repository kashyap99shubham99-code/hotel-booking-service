package com.epam.hotel.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class RoomTypeDto {

	private int id;
	

	private String roomName;
	

	private float rentPerDay;
	

	private int roomCapacity;
	

	private Boolean isActive;
}
