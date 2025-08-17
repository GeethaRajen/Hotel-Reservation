package com.geetha.domain.repository;

import com.geetha.application.dto.RoomDto;
import com.geetha.domain.entity.Room;
import com.geetha.domain.entity.RoomId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, RoomId> {
    //add rooms save()
    // update room availability
    @Query("UPDATE Room r SET r.isAvailable =:status WHERE r.roomId.roomNo = :roomNo " +
            "AND r.roomId.hotelId = :hotelId")
    public void updateRoomAvailability(@Param("status") boolean isAvailable,
                                       @Param("roomNo") Integer roomNo,
                                       @Param("hotelId") Integer hotelId);

    @Query("SELECT r from Room r WHERE r.hotel.hotelId = :hotelId")
    public List<Room> getRoomsByHotelId(Integer hotelId);

    public List<Room> findByHotelHotelId(Integer hotelId);

    List<Room> findByIsAvailable(boolean isAvailable);

    //get list of rooms - findAll
    //get list of rooms by status - findByIsAvailable
}
