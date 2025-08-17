package com.geetha.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record HotelDto(Integer hotelId,
                       @NotBlank
                       String hotelName,
                       @NotBlank
                       String street,
                       @NotBlank
                       String city,
                       @NotBlank
                       String state,
                       @Size(min=6,max=6,message = "Pincode should be of length 6")
                       int pinCode,
                       List<RoomDto> rooms
                       ) {
}
