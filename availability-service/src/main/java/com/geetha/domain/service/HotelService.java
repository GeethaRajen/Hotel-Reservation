package com.geetha.domain.service;

import com.geetha.application.dto.HotelRequestDto;
import com.geetha.application.dto.HotelResponseDto;

import java.util.List;

public interface HotelService {
    HotelResponseDto addHotel(HotelRequestDto hotel);

    HotelResponseDto getHotel(Integer hotelId);

    List<HotelResponseDto> getAllHotels();
}
