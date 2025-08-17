package com.geetha.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Room {
    @EmbeddedId
    private RoomId roomId;

    @MapsId("hotelId")
    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private boolean isAvailable = true;

    @Override
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", hotelName=" + hotel.getHotelName() +
                ", isAvailable=" + isAvailable +
                '}';
    }
}