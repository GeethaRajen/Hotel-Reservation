package com.geetha.domain.service;

import com.geetha.application.dto.RoomDto;
import com.geetha.domain.entity.Room;

import java.util.List;

public interface RoomService {
    //get list of rooms - findAll
    //get list of rooms by status - findByIsAvailable
    //add rooms save()
    // update room availability

    RoomDto addRoom(RoomDto dto);

    void updateRoomAvailability(boolean isAvailable, Integer roomNo, Integer hotelId);

    List<RoomDto> getRoomsByHotelId(Integer hotelId);

    List<RoomDto> getRoomsByAvailability(boolean isAvailable);
}