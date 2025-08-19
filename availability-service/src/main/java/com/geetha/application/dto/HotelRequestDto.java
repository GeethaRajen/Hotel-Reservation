package com.geetha.application.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record HotelRequestDto(@NotBlank
                              String hotelName,
                              @NotBlank
                              String street,
                              @NotBlank
                              String city,
                              @NotBlank
                              String state,
                              @Max(999999)
                              @Min(111111)
                              int pinCode) {
}
