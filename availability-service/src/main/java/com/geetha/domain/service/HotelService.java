package com.geetha.domain.service;

import com.geetha.application.dto.HotelDto;
import com.geetha.domain.entity.Hotel;

import java.util.List;

public interface HotelService {
    HotelDto addHotel(HotelDto hotel);

    HotelDto getHotel(Integer hotelId);

    List<HotelDto> getAllHotels();
}
