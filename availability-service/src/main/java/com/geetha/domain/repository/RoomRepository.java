package com.geetha.domain.repository;

import com.geetha.domain.entity.Room;
import com.geetha.domain.entity.RoomId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, RoomId> {

    List<Room> findByHotelHotelId(Integer hotelId);

    List<Room> findByIsAvailableAndHotelHotelId(boolean isAvailable, Integer hotelId);
}
