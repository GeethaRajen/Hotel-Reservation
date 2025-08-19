package com.geetha.application.mapper;

import com.geetha.application.dto.HotelRequestDto;
import com.geetha.application.dto.HotelResponseDto;
import com.geetha.application.dto.RoomDto;
import com.geetha.domain.entity.Address;
import com.geetha.domain.entity.Hotel;
import com.geetha.domain.entity.Room;
import com.geetha.domain.entity.RoomId;

import java.util.List;

public final class CommonMapper {
    public static HotelResponseDto toHotelDto(Hotel hotel) {
        List<RoomDto> roomsDtoList = null;
        if(hotel.getRoomList() != null)
            roomsDtoList = hotel.getRoomList().stream()
                .map(CommonMapper::toRoomDto)
                .toList();
        return new HotelResponseDto(hotel.getHotelId(),
                hotel.getHotelName(),
                hotel.getAddress().getStreet(),
                hotel.getAddress().getCity(),
                hotel.getAddress().getState(),
                hotel.getAddress().getPincode(),
                roomsDtoList);
    }

    public static Hotel requestDtoToHotelEntity(HotelRequestDto dto) {
        Hotel hotel = new Hotel();
        Address addr = new Address();
        addr.setCity(dto.city());
        addr.setState(dto.state());
        addr.setStreet(dto.street());
        addr.setPincode(dto.pinCode());

        hotel.setHotelName(dto.hotelName());
        hotel.setAddress(addr);

        return hotel;
    }

    public static Hotel responseDtoToHotelEntity(HotelResponseDto dto) {
        Hotel hotel = new Hotel();
        Address addr = new Address();
        addr.setCity(dto.city());
        addr.setState(dto.state());
        addr.setStreet(dto.street());
        addr.setPincode(dto.pinCode());

        hotel.setHotelId(dto.hotelId());
        hotel.setHotelName(dto.hotelName());
        hotel.setAddress(addr);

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
