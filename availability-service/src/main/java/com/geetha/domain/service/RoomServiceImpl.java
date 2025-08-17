package com.geetha.domain.service;

import com.geetha.application.dto.RoomDto;
import com.geetha.application.mapper.CommonMapper;
import com.geetha.domain.entity.Hotel;
import com.geetha.domain.entity.Room;
import com.geetha.domain.repository.RoomRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class RoomServiceImpl implements RoomService {

    private final HotelService hotelService;
    private final RoomRepository repository;

    public RoomServiceImpl(RoomRepository repository, HotelService hotelService) {
        this.repository = repository;
        this.hotelService = hotelService;
    }

    @Override
    public RoomDto addRoom(RoomDto dto) {
        log.info("Retrieving Hotel object for Room {}", dto);
        Hotel hotel = CommonMapper.toHotelEntity(hotelService.getHotel(dto.hotelId()));
        Room room = CommonMapper.toRoomEntity(dto);
        room.setHotel(hotel);
        log.info("Creating room for hotel {}", hotel);
        return CommonMapper.toRoomDto(repository.save(room));
    }

    @Override
    public void updateRoomAvailability(boolean isAvailable, Integer roomNo, Integer hotelId) {
        log.info("Updating Availability @ Room No {} in Hotel {} to {}", roomNo, hotelId, isAvailable);
        repository.updateRoomAvailability(isAvailable, roomNo, hotelId);
    }

    @Override
    public List<RoomDto> getRoomsByHotelId(Integer hotelId) {
        log.info("Get all rooms in Hotel {}", hotelId);
        return repository.findByHotelHotelId(hotelId).stream().map(CommonMapper::toRoomDto).toList();
    }

    @Override
    public List<RoomDto> getRoomsByAvailability(boolean isAvailable) {
        log.info("Get all rooms with available status {}", isAvailable);
        return repository.findByIsAvailable(isAvailable).stream().map(CommonMapper::toRoomDto).toList();
    }
}