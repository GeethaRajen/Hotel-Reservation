package com.geetha.application.mapper;

import com.geetha.application.dto.HotelDto;
import com.geetha.application.dto.RoomDto;
import com.geetha.domain.entity.Address;
import com.geetha.domain.entity.Hotel;
import com.geetha.domain.entity.Room;
import com.geetha.domain.entity.RoomId;

import java.util.ArrayList;
import java.util.List;

public final class CommonMapper {
    public static HotelDto toHotelDto(Hotel hotel) {
        List<RoomDto> roomsDtoList = hotel.getRoomList()
                .stream()
                .map(CommonMapper::toRoomDto)
                .toList();
        return new HotelDto(hotel.getHotelId(),
                hotel.getHotelName(),
                hotel.getAddress().getStreet(),
                hotel.getAddress().getCity(),
                hotel.getAddress().getState(),
                hotel.getAddress().getPinCode(),
                roomsDtoList);
    }

    public static Hotel toHotelEntity(HotelDto dto) {
        Hotel hotel = new Hotel();
        Address addr = new Address();
        addr.setCity(dto.city());
        addr.setState(dto.state());
        addr.setStreet(dto.street());
        addr.setPinCode(dto.pinCode());

        hotel.setHotelName(dto.hotelName());
        hotel.setAddress(addr);
        hotel.setRoomList(new ArrayList<Room>());

        return hotel;
    }

    public static RoomDto toRoomDto(Room room) {
        return new RoomDto(room.getRoomId().getRoomNo(),
                room.getRoomId().getHotelId(),
                room.isAvailable());
    }

    public static Room toRoomEntity(RoomDto dto) {
        RoomId roomId = new RoomId(dto.roomNo(), dto.hotelId());
        Room room = new Room();
        room.setRoomId(roomId);
        room.setAvailable(dto.isAvailable());
        return room;
    }
}
