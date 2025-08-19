package com.geetha.application.dto;

import java.util.List;

public record HotelResponseDto(Integer hotelId,
                       String hotelName,
                       String street,
                       String city,
                       String state,
                       int pinCode,
                               List<RoomDto> rooms
                       ) {
}
