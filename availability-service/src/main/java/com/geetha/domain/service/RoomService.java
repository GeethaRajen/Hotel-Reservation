package com.geetha.domain.service;

import com.geetha.application.dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto addRoom(RoomDto dto);

    void updateRoomAvailability(RoomDto dto);

    List<RoomDto> getRoomsByHotelId(Integer hotelId);

    List<RoomDto> getRoomsByAvailability(Integer hotelId, boolean isAvailable);
}