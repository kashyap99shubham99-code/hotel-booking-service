package com.epam.guest.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor          // ← REQUIRED
public class ApiResponse<T> {

    private T data;
    private LocalDate date;
    private String message;

}
